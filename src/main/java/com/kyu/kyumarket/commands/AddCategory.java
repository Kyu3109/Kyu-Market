package com.kyu.kyumarket.commands;

import com.kyu.kyumarket.KyuMarket;
import com.kyu.kyumarket.market.DataMarket;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

import javax.annotation.Nonnull;

public class AddCategory extends CommandBase {
    @Override
    @Nonnull
    public String getName(){
        return "category";
    }

    @Override
    @Nonnull
    public String getUsage(@Nonnull ICommandSender sender){
        return "/category <type> <name>";
    }

    @Override
    public void execute(@Nonnull MinecraftServer server, @Nonnull ICommandSender sender, @Nonnull String[] args) throws CommandException {
        if(args.length < 2){
            throw new CommandException("Enter name");
        }

        try {
            DataMarket.TYPES type = DataMarket.TYPES.valueOf(args[0]);
            boolean created = KyuMarket.dataMarket.addCategory(args[1], type);
            System.out.println(created);
        }catch (Exception e){
            throw new CommandException("Invalid argument");
        }
    }
}
