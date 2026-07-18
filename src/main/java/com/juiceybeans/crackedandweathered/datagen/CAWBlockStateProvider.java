package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.init.ModBlocks;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.MultiPartBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.List;

public class CAWBlockStateProvider extends BlockStateProvider {

    public CAWBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CrackedAndWeathered.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        createMultiface(ModBlocks.CRACKED_OVERLAY.get());
    }

    public void createMultiface(Block block) {
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String path = blockId.getPath();

        ModelFile template = models().withExistingParent(path, modLoc("block/caw_multiface"))
                .texture("texture", modLoc("block/" + path));

        List<BooleanProperty> faceProperties = block.getStateDefinition()
                .getProperties()
                .stream()
                .filter(p -> p instanceof BooleanProperty)
                .map(p -> (BooleanProperty) p)
                .toList();

        MultiPartBlockStateBuilder builder = getMultipartBuilder(block);

        for (BooleanProperty prop : faceProperties) {
            builder.part().modelFile(template).addModel().condition(prop, true);
        }
    }
}
