package com.juiceybeans.crackedandweathered;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(CrackedAndWeathered.MOD_ID)
public class CrackedAndWeathered {
    public static final String MOD_ID = "crackedandweathered";
    private static final Logger LOGGER = LogUtils.getLogger();

    public CrackedAndWeathered() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
    }
}
