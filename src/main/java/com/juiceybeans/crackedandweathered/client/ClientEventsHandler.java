package com.juiceybeans.crackedandweathered.client;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.block.HueOverlayBlock;
import com.juiceybeans.crackedandweathered.init.CAWBlocks;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = CrackedAndWeathered.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
@SuppressWarnings("removal")
public class ClientEventsHandler {

    @SubscribeEvent
    public static void registerRenderLayers(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (RegistryObject<Block> block : CAWBlocks.BLOCKS.getEntries()) {
                ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.translucent());
            }
        });
    }

    @SubscribeEvent
    public static void registerBlockColorHandlers(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> {
            if (state.getBlock() instanceof HueOverlayBlock hueBlock) {
                DyeColor dye = hueBlock.getColor();
                float[] rgb = dye.getTextureDiffuseColors();
                int r = (int) (rgb[0] * 255);
                int g = (int) (rgb[1] * 255);
                int b = (int) (rgb[2] * 255);
                return (r << 16) | (g << 8) | b;
            }
            return -1;
        }, CAWBlocks.HUE_OVERLAYS.stream()
                .map(block -> (HueOverlayBlock) block.get())
                .toArray(HueOverlayBlock[]::new));
    }

    @SubscribeEvent
    public static void registerItemColorHandlers(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> {
            if (stack.getItem() instanceof BlockItem blockItem) {
                Block block = blockItem.getBlock();
                if (block instanceof HueOverlayBlock hueBlock) {
                    float[] rgb = hueBlock.getColor().getTextureDiffuseColors();
                    int r = (int) (rgb[0] * 255);
                    int g = (int) (rgb[1] * 255);
                    int b = (int) (rgb[2] * 255);
                    return (r << 16) | (g << 8) | b;
                }
            }
            return -1;
        }, CAWBlocks.HUE_OVERLAYS.stream()
                .map(block -> (HueOverlayBlock) block.get())
                .toArray(HueOverlayBlock[]::new));
    }
}
