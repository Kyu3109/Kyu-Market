package com.kyu.kyumarket.commands;

import com.kyu.kyumarket.KyuMarket;
import com.kyu.kyumarket.market.DataMarket;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;

import javax.annotation.Nonnull;

public class AddItem extends CommandBase {
    @Override
    @Nonnull
    public String getName(){
        return "additem";
    }

    @Override
    @Nonnull
    public String getUsage(@Nonnull ICommandSender sender){
        return "/additem <buy or sell> <category> <amount>";
    }

    @Override
    public void execute(@Nonnull MinecraftServer minecraftServer, @Nonnull ICommandSender sender, @Nonnull String[] args) throws CommandException {
        if(!(sender instanceof EntityPlayer)){
            return;
        }
        else if(!sender.canUseCommand(2, getName())){
            return;
        }

        EntityPlayer player = (EntityPlayer) sender.getCommandSenderEntity();
        ItemStack itemStack = player.getHeldItemMainhand();
        System.out.println(KyuMarket.dataMarket.addItem(args[1], DataMarket.TYPES.valueOf(args[0]), itemStack.getItem().getRegistryName(), itemStack.getCount(), parseInt(args[2])));
    }
}
