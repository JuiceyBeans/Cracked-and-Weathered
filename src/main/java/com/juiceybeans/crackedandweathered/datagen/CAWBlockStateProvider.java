package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.init.CAWBlocks;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.MultiPartBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.List;

public class CAWBlockStateProvider extends BlockStateProvider {

    private static final List<BooleanProperty> MULTIFACE_PROPERTIES = List.of(
            BlockStateProperties.NORTH,
            BlockStateProperties.SOUTH,
            BlockStateProperties.EAST,
            BlockStateProperties.WEST,
            BlockStateProperties.UP,
            BlockStateProperties.DOWN);

    public CAWBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CrackedAndWeathered.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        CAWBlocks.BLOCKS.getEntries().forEach(block -> {
            if (!CAWBlocks.HUE_OVERLAYS.contains(block)) {
                createMultiface(block.get());
            } else {
                createHueOverlay(block.get());
            }
        });
    }

    public void createMultiface(Block block) {
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String path = blockId.getPath();

        createMultiface(block, modLoc("block/" + path));
    }

    public void createHueOverlay(Block block) {
        createMultiface(block, modLoc("block/hue_overlay"));
    }

    public void createMultiface(Block block, ResourceLocation textureLoc) {
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String path = blockId.getPath();

        ModelFile template = models().withExistingParent(path, modLoc("block/caw_multiface"))
                .texture("texture", textureLoc);

        MultiPartBlockStateBuilder builder = getMultipartBuilder(block);

        for (BooleanProperty prop : MULTIFACE_PROPERTIES) {
            int rotX = 0, rotY = 0;
            boolean hasRotation = false;
            if (prop == BlockStateProperties.NORTH) {
                // no rotation
            } else if (prop == BlockStateProperties.EAST) {
                rotY = 90;
                hasRotation = true;
            } else if (prop == BlockStateProperties.SOUTH) {
                rotY = 180;
                hasRotation = true;
            } else if (prop == BlockStateProperties.WEST) {
                rotY = 270;
                hasRotation = true;
            } else if (prop == BlockStateProperties.UP) {
                rotX = 270;
                hasRotation = true;
            } else if (prop == BlockStateProperties.DOWN) {
                rotX = 90;
                hasRotation = true;
            }

            builder.part()
                    .modelFile(template)
                    .rotationX(rotX)
                    .rotationY(rotY)
                    .uvLock(hasRotation)
                    .addModel()
                    .condition(prop, true);

            MultiPartBlockStateBuilder.PartBuilder partAllFalse = builder.part()
                    .modelFile(template)
                    .rotationX(rotX)
                    .rotationY(rotY)
                    .uvLock(hasRotation)
                    .addModel();

            for (BooleanProperty p : MULTIFACE_PROPERTIES) {
                partAllFalse.condition(p, false);
            }
        }
    }
}
