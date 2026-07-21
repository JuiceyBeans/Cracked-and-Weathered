package com.juiceybeans.crackedandweathered.block;

import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.MultifaceSpreader;

public class BaseMultifaceBlock extends MultifaceBlock {

    public BaseMultifaceBlock(Properties properties) {
        super(properties.noCollission());
    }

    @Override
    public MultifaceSpreader getSpreader() {
        return null;
    }
}
