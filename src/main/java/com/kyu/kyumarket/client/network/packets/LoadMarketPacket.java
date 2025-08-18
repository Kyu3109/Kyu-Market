package com.kyu.kyumarket.client.network.packets;

import com.kyu.kyumarket.client.market.Market;
import com.kyu.kyumarket.market.DataMarket;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class LoadMarketPacket implements IMessage {
    private byte[] compressedNBT;
    private NBTTagCompound marketNBT;

    public LoadMarketPacket(){}

    public LoadMarketPacket(NBTTagCompound nbt){
        try{
            ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
            CompressedStreamTools.writeCompressed(nbt, byteStream);
            this.compressedNBT = byteStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void fromBytes(ByteBuf buf){
        int length = buf.readInt();
        this.compressedNBT = new byte[length];
        buf.readBytes(this.compressedNBT);
        try {
            this.marketNBT = CompressedStreamTools.readCompressed(new ByteArrayInputStream(this.compressedNBT));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void toBytes(ByteBuf buf){
        buf.writeInt(compressedNBT.length);
        buf.writeBytes(this.compressedNBT);
    }

    public static class Handler implements IMessageHandler<LoadMarketPacket, IMessage>{
        @Override
        public IMessage onMessage(LoadMarketPacket msg, MessageContext ctx){
            Market.addDataMarketSP(new DataMarket.DataMarketSP(msg.marketNBT));
            return null;
        }
    }
}
