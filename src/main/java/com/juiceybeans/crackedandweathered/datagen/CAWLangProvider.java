package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;
import com.juiceybeans.crackedandweathered.init.CAWBlocks;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;

import java.util.Arrays;
import java.util.stream.Collectors;

public class CAWLangProvider extends LanguageProvider {

    public CAWLangProvider(PackOutput output, String locale) {
        super(output, CrackedAndWeathered.MOD_ID, locale);
    }

    @Override
    protected void addTranslations() {
        this.add("creativetab.cracked_and_weathered_tab", "Cracked and Weathered");
        CAWBlocks.BLOCKS.getEntries().forEach(block -> {
            this.add(block.get(), getLocalisedName(block.get()));
        });
    }

    private static String getLocalisedName(Block block) {
        var id = BuiltInRegistries.BLOCK.getKey(block).getPath();

        return Arrays.stream(id.split("_"))
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }
}
