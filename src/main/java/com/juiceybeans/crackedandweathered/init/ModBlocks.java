package com.juiceybeans.crackedandweathered.init;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.block.BaseMultifaceBlock;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS,
            CrackedAndWeathered.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
            CrackedAndWeathered.MOD_ID);

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));

        return toReturn;
    }

    public static final RegistryObject<Block> CRACKED_OVERLAY = registerBlock("cracked_overlay",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.of()));
    public static final RegistryObject<Block> MOSSY_OVERLAY = registerBlock("mossy_overlay",
            () -> new BaseMultifaceBlock(BlockBehaviour.Properties.of()));

    public static void init(IEventBus bus) {
        ITEMS.register(bus);
        BLOCKS.register(bus);
    }
}
