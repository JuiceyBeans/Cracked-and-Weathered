package com.juiceybeans.crackedandweathered.block;

import net.minecraft.world.item.DyeColor;

public class HueOverlayBlock extends BaseMultifaceBlock {

    private final DyeColor color;

    public HueOverlayBlock(DyeColor color, Properties properties) {
        super(properties);
        this.color = color;
    }

    public DyeColor getColor() {
        return this.color;
    }
}
