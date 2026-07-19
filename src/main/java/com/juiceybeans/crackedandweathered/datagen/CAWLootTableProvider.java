package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.init.CAWBlocks;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.Set;

public class CAWLootTableProvider {

    public static LootTableProvider create(PackOutput output) {
        return new LootTableProvider(output, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(CAWBlockLootTables::new, LootContextParamSets.BLOCK)));
    }

    public static class CAWBlockLootTables extends BlockLootSubProvider {

        protected CAWBlockLootTables() {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }

        @Override
        protected void generate() {
            CAWBlocks.BLOCKS.getEntries().forEach(block -> {
                this.dropSelf(block.get());
            });
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return CAWBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
        }
    }
}
