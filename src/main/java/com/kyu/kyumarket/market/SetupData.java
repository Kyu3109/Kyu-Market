package com.kyu.kyumarket.market;

import com.kyu.kyucore.api.data.SetupedDataEvent;
import com.kyu.kyucore.data.DataManager;
import com.kyu.kyumarket.KyuMarket;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = KyuMarket.MODID)
public class SetupData {
    @SubscribeEvent
    public static void setupData(SetupedDataEvent event){
        KyuMarket.data = DataManager.newData(KyuMarket.MODID);
        KyuMarket.dataMarket = new DataMarket();
    }
}
