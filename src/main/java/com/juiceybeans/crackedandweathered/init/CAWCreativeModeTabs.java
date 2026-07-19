package com.juiceybeans.crackedandweathered.init;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CAWCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, CrackedAndWeathered.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CAW_TAB = CREATIVE_MODE_TABS.register(
            "cracked_and_weathered_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(CAWBlocks.CRACKED_OVERLAY_TYPE_A.get()))
                    .title(Component.translatable("creativetab.cracked_and_weathered_tab"))
                    .displayItems((param, output) -> {
                        for (RegistryObject<Block> block : CAWBlocks.BLOCKS.getEntries()) {
                            output.accept(block.get());
                        }
                    })
                    .build());

    public static void init(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
    }
}
