package com.juiceybeans.crackedandweathered;

import com.juiceybeans.crackedandweathered.init.ModBlocks;
import com.juiceybeans.crackedandweathered.init.ModCreativeModeTabs;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

@Mod(CrackedAndWeathered.MOD_ID)
public class CrackedAndWeathered {

    public static final String MOD_ID = "crackedandweathered";
    private static final Logger LOGGER = LogUtils.getLogger();

    public CrackedAndWeathered() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.init(bus);
        ModCreativeModeTabs.init(bus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
