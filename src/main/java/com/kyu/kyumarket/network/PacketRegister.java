package com.kyu.kyumarket.network;

import com.kyu.kyumarket.KyuMarket;
import com.kyu.kyumarket.client.network.packets.LoadMarketPacket;
import com.kyu.kyumarket.network.packets.MarketPlacePacket;
import net.minecraftforge.fml.relauncher.Side;

public class PacketRegister {
    public static int id;

    public static void register(){
        KyuMarket.NETWORK.registerMessage(MarketPlacePacket.Handler.class, MarketPlacePacket.class, id++, Side.SERVER);
        KyuMarket.NETWORK.registerMessage(LoadMarketPacket.Handler.class, LoadMarketPacket.class, id++, Side.CLIENT);
    }
}
