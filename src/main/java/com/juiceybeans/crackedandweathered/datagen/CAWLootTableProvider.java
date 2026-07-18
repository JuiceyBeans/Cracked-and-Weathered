package com.juiceybeans.crackedandweathered.datagen;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class CAWLootTableProvider extends LootTableProvider {

    public CAWLootTableProvider(PackOutput output, Set<ResourceLocation> requiredTables,
                                List<SubProviderEntry> subProviders) {
        super(output, requiredTables, subProviders);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return super.run(output);
    }
}
