package com.kyu.kyumarket.client.market;

import com.kyu.kyumarket.market.DataMarket;
import net.minecraft.nbt.NBTTagCompound;

public class Market {
    public static DataMarket.DataMarketSP dataMarketSP = new DataMarket.DataMarketSP(new NBTTagCompound());

    public static void addDataMarketSP(DataMarket.DataMarketSP dataMarket){
        dataMarketSP = dataMarket;
        System.out.println("Carregado");
        System.out.println(dataMarket.MARKET);
    }
}
