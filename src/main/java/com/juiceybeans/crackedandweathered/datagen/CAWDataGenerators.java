package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = CrackedAndWeathered.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CAWDataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), CAWLootTableProvider.create(packOutput));
        generator.addProvider(event.includeServer(),
                new CAWBlockTagsProvider(packOutput, lookupProvider, existingFileHelper));

        generator.addProvider(event.includeClient(), new CAWBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new CAWItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new CAWLangProvider(packOutput, "en_us"));
    }
}
