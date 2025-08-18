package com.kyu.kyumarket.network.packets;

import com.kyu.kyumarket.KyuMarket;
import com.kyu.kyumarket.client.network.packets.LoadMarketPacket;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MarketPlacePacket implements IMessage {
    private int marketLength;

    public MarketPlacePacket(){}

    public MarketPlacePacket(int marketLength){
        this.marketLength = marketLength;
    }

    @Override
    public void fromBytes(ByteBuf buf){
        this.marketLength = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf){
        buf.writeInt(this.marketLength);
    }

    public static class Handler implements IMessageHandler<MarketPlacePacket, IMessage>{
        @Override
        public IMessage onMessage(MarketPlacePacket msg, MessageContext ctx){
            System.out.println("passou");
            if(msg.marketLength == KyuMarket.dataMarket.getMarketLength()){
                return null;
            }

            return new LoadMarketPacket(KyuMarket.dataMarket.MARKET);
        }
    }
}
