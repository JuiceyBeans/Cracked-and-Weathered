package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.init.CAWBlocks;

import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class CAWItemModelProvider extends ItemModelProvider {

    public CAWItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CrackedAndWeathered.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        CAWBlocks.BLOCKS.getEntries().forEach(block -> {
            var item = ForgeRegistries.ITEMS.getKey(block.get().asItem());
            assert item != null;

            if (CAWBlocks.HUE_OVERLAYS.contains(block)) {
                this.getBuilder(item.toString())
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", CrackedAndWeathered.id("block/hue_overlay"));
            } else {
                this.getBuilder(item.toString())
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", CrackedAndWeathered.id("block/" + item.getPath()));
            }
        });
    }
}
