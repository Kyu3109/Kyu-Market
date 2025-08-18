package com.kyu.kyumarket.market;

import com.kyu.kyumarket.KyuMarket;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class DataMarket {
    private final String fileName = "market";
    public NBTTagCompound MARKET = new NBTTagCompound();

    public DataMarket(){
        MARKET.setTag(TYPES.buy.name(), new NBTTagCompound());
        MARKET.setTag(TYPES.sell.name(), new NBTTagCompound());
        CompletableFuture<NBTTagCompound> future = KyuMarket.data.readFile(fileName);

        future.thenAccept(nbt -> {
            this.MARKET = nbt;
            save();
        });
    }

    public boolean addCategory(String name, TYPES type){
        if(MARKET.getCompoundTag(type.name()).hasKey(name)){
            return false;
        }

        MARKET.getCompoundTag(type.name()).setTag(name, new NBTTagCompound());
        save();
        return true;
    }

    public boolean addItem(String categoryName, TYPES type, ResourceLocation resource, int quantity, int value){
        if(!MARKET.getCompoundTag(type.name()).hasKey(categoryName)){
            return false;
        }

        NBTTagCompound category = MARKET.getCompoundTag(type.name()).getCompoundTag(categoryName);

        NBTTagCompound item = new NBTTagCompound();
        item.setInteger("count", quantity);
        item.setInteger("value", value);
        category.setTag(resource.toString(), item);
        save();
        return true;
    }

    public List<ItemStack> getItemList(TYPES type){
        List<ItemStack> list = new ArrayList<>();
        NBTTagCompound category = MARKET.getCompoundTag(type.name());

        for(String key : category.getKeySet()){
            NBTTagCompound itemInfo = category.getCompoundTag(key);
            ResourceLocation resourceLocation = new ResourceLocation(key);
            Item item = ForgeRegistries.ITEMS.getValue(resourceLocation);
            assert item != null;
            list.add(new ItemStack(item, itemInfo.getInteger("count")));
        }

        return list;
    }

    public HashMap<String, NBTTagCompound> getAllItems(TYPES type){
        HashMap<String, NBTTagCompound> items = new HashMap<>();
        NBTTagCompound tag = MARKET.getCompoundTag(type.name());

        for(String category : tag.getKeySet()){
            for(String item : tag.getCompoundTag(category).getKeySet()){
                items.put(item, tag.getCompoundTag(category).getCompoundTag(item));
            }
        }

        return items;
    }

    public MarketItem getItemByName(TYPES type, String name){
        HashMap<String, NBTTagCompound> items = getAllItems(type);

        for(String itemName : items.keySet()){
            if(itemName.contains(name)){
                return new MarketItem(Item.getByNameOrId(itemName), items.get(itemName));
            }
        }
        return null;
    }

    public int getMarketLength(){
        Set<String> types = this.MARKET.getKeySet();
        int length = types.size();

        for(String typeKey : types){
            Set<String> categorys = this.MARKET.getCompoundTag(typeKey).getKeySet();
            length+= categorys.size();
        }

        System.out.println(length);
        return length;
    }

    private void save(){
        KyuMarket.data.writeFile(fileName, MARKET);
    }

    public enum TYPES{
        buy, sell
    }

    @SideOnly(value = Side.CLIENT)
    public static class DataMarketSP{
        public NBTTagCompound MARKET;

        public DataMarketSP(NBTTagCompound market){
            this.MARKET = market;
        }

        public List<ItemStack> getItemList(TYPES type){
            List<ItemStack> list = new ArrayList<>();
            NBTTagCompound category = MARKET.getCompoundTag(type.name());

            for(String key : category.getKeySet()){
                NBTTagCompound itemInfo = category.getCompoundTag(key);
                ResourceLocation resourceLocation = new ResourceLocation(key);
                Item item = ForgeRegistries.ITEMS.getValue(resourceLocation);
                assert item != null;
                list.add(new ItemStack(item, itemInfo.getInteger("count")));
            }

            return list;
        }

        public int getMarketLength(){
            if(this.MARKET == null){
                return 0;
            }

            Set<String> types = this.MARKET.getKeySet();
            int length = types.size();

            for(String typeKey : types){
                Set<String> categorys = this.MARKET.getCompoundTag(typeKey).getKeySet();
                length+= categorys.size();
            }

            return length;
        }
    }

    public static class MarketItem{
        public final Item item;
        public final NBTTagCompound marketNBT;

        public MarketItem(Item item, NBTTagCompound marketNBT){
            this.item = item;
            this.marketNBT = marketNBT;
        }
    }
}
