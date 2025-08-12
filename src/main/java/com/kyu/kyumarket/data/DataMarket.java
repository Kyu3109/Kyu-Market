package com.kyu.kyumarket.data;

import com.kyu.kyumarket.KyuMarket;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

import java.util.concurrent.CompletableFuture;

public class DataMarket {
    private final String fileName = "market";
    public NBTTagCompound MARKET;

    public DataMarket(){
        CompletableFuture<NBTTagCompound> future = KyuMarket.data.readFile(fileName);

        if(future == null){
            this.MARKET = new NBTTagCompound();
            this.MARKET.setTag("buy", new NBTTagCompound());
            this.MARKET.setTag("sell", new NBTTagCompound());
            return;
        }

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

    private void save(){
        KyuMarket.data.writeFile(fileName, MARKET);
    }

    public enum TYPES{
        buy, sell;
    }
}
