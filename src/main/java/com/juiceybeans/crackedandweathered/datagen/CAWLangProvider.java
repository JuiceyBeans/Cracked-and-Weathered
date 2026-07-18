package com.juiceybeans.crackedandweathered.datagen;

import com.juiceybeans.crackedandweathered.CrackedAndWeathered;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class CAWLangProvider extends LanguageProvider {

    public CAWLangProvider(PackOutput output, String locale) {
        super(output, CrackedAndWeathered.MOD_ID, locale);
    }

    @Override
    protected void addTranslations() {}
}
