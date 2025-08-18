package com.kyu.kyumarket;

import com.kyu.kyucore.data.Data;
import com.kyu.kyumarket.commands.*;
import com.kyu.kyumarket.market.DataMarket;
import com.kyu.kyumarket.network.PacketRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.*;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import org.apache.logging.log4j.Logger;

@Mod(modid = KyuMarket.MODID, name = KyuMarket.NAME, version = KyuMarket.VERSION)
public class KyuMarket
{
    public static final String MODID = "kyumarket";
    public static final String NAME = "Kyu Market";
    public static final String VERSION = "0.1";
    public static final SimpleNetworkWrapper NETWORK = new SimpleNetworkWrapper(MODID);
    public static Data data;
    public static DataMarket dataMarket;

    private static Logger logger;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        logger = event.getModLog();
    }

    @EventHandler
    public void init(FMLInitializationEvent event){
    }

    @EventHandler
    public void serverStarting(FMLServerStartingEvent event){
        PacketRegister.register();
        event.registerServerCommand(new AddItem());
        event.registerServerCommand(new AddCategory());
        event.registerServerCommand(new BuyItemCommand());
    }
}
