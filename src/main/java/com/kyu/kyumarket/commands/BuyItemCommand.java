package com.kyu.kyumarket.commands;

import com.kyu.kyucore.koins.PlayerKoin;
import com.kyu.kyumarket.KyuMarket;
import com.kyu.kyumarket.market.DataMarket;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;

import javax.annotation.Nonnull;

public class BuyItemCommand extends CommandBase {
    @Override
    @Nonnull
    public String getName(){
        return "buy";
    }

    @Override
    @Nonnull
    public String getUsage(@Nonnull ICommandSender sender){
        return "/buy <name>";
    }

    @Override
    public void execute(@Nonnull MinecraftServer server, @Nonnull ICommandSender sender, @Nonnull String[] args) throws CommandException {
        if(!(sender instanceof EntityPlayer)){
            return;
        }

        else if(args.length == 0){
            return;
        }


        EntityPlayer player = (EntityPlayer) sender.getCommandSenderEntity();
        DataMarket.MarketItem buyItem = KyuMarket.dataMarket.getItemByName(DataMarket.TYPES.buy, args[0]);
        if(buyItem == null){
            throw new CommandException("Not avaible item");
        }

        PlayerKoin playerKoin = new PlayerKoin(player);
        int value = buyItem.marketNBT.getInteger("value");

        if(playerKoin.getKoins() < value){
            throw new CommandException("You do't have money to this item");
        }

        player.inventory.addItemStackToInventory(new ItemStack(buyItem.item, buyItem.marketNBT.getInteger("count")));
        playerKoin.removeKoins(buyItem.marketNBT.getInteger("value"));
    }
}
