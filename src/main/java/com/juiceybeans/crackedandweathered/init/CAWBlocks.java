package com.juiceybeans.crackedandweathered.init;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.block.BaseMultifaceBlock;
import com.juiceybeans.crackedandweathered.block.HueOverlayBlock;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class CAWBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS,
            CrackedAndWeathered.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
            CrackedAndWeathered.MOD_ID);

    public static List<RegistryObject<? extends Block>> HUE_OVERLAYS = new ArrayList<>();

    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_A = registerBlock("cracked_overlay_type_a",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_A_LIGHT = registerBlock(
            "cracked_overlay_type_a_light",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_B = registerBlock("cracked_overlay_type_b",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_C = registerBlock("cracked_overlay_type_c",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_D = registerBlock("cracked_overlay_type_d",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_E = registerBlock("cracked_overlay_type_e",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_E_DARK = registerBlock("cracked_overlay_type_e_dark",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_F = registerBlock("cracked_overlay_type_f",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_F_DARK = registerBlock("cracked_overlay_type_f_dark",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_G = registerBlock("cracked_overlay_type_g",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));
    public static final RegistryObject<Block> CRACKED_OVERLAY_TYPE_G_DARK = registerBlock("cracked_overlay_type_g_dark",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));

    public static final RegistryObject<Block> MOSSY_OVERLAY_TYPE_A = registerBlock("mossy_overlay_type_a",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK)));
    public static final RegistryObject<Block> MOSSY_OVERLAY_TYPE_B = registerBlock("mossy_overlay_type_b",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK)));
    public static final RegistryObject<Block> MOSSY_OVERLAY_TYPE_C = registerBlock("mossy_overlay_type_c",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK)));
    public static final RegistryObject<Block> MOSSY_OVERHANG = registerBlock("mossy_overhang",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK)));

    public static final RegistryObject<Block> CREATIVE_ICON = registerBlock("creative_icon",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));

    public static void registerHueOverlays() {
        for (DyeColor color : DyeColor.values()) {
            var block = registerBlock(color.getName() + "_hue_overlay",
                    () -> new HueOverlayBlock(color, BlockBehaviour.Properties.copy(Blocks.CRACKED_STONE_BRICKS)));

            HUE_OVERLAYS.add(block);
        }
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));

        return toReturn;
    }

    public static void init(IEventBus bus) {
        registerHueOverlays();

        ITEMS.register(bus);
        BLOCKS.register(bus);
    }
}
