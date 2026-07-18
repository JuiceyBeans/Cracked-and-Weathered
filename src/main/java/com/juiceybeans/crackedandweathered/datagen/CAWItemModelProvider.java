package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;

import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class CAWItemModelProvider extends ItemModelProvider {

    public CAWItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CrackedAndWeathered.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {}
}
