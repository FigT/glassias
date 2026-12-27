package us.figt.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;
import us.figt.blocks.GlassiasBlocks;

import java.util.concurrent.CompletableFuture;

public class GlassiasEnglishLangProvider extends FabricLanguageProvider {

    public GlassiasEnglishLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider registryLookup, @NonNull TranslationBuilder translationBuilder) {
        translationBuilder.add(GlassiasBlocks.GLASS_STAIRS, "Glass Stairs");
        translationBuilder.add(GlassiasBlocks.GLASS_SLAB, "Glass Slab");
        translationBuilder.add(GlassiasBlocks.GLASS_VERTICAL_SLAB, "Glass Vertical Slab");
    }
}
