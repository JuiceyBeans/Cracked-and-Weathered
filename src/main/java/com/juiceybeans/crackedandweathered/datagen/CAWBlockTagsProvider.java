package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.init.CAWBlockTags;
import com.juiceybeans.crackedandweathered.init.CAWBlocks;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nullable;

public class CAWBlockTagsProvider extends BlockTagsProvider {

    public CAWBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CrackedAndWeathered.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var hueTag = this.tag(CAWBlockTags.HUE_OVERLAYS_TAG);
        CAWBlocks.HUE_OVERLAYS.forEach(block -> hueTag.add(block.get()));
    }
}
