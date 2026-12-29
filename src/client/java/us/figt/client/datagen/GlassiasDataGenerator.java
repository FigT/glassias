package us.figt.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jspecify.annotations.NonNull;
import us.figt.client.datagen.providers.GlassiasBlockLootTableProvider;
import us.figt.client.datagen.providers.GlassiasEnglishLangProvider;
import us.figt.client.datagen.providers.GlassiasModelProvider;
import us.figt.client.datagen.providers.GlassiasRecipeProvider;

public class GlassiasDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        // client
        pack.addProvider(GlassiasModelProvider::new);
        pack.addProvider(GlassiasEnglishLangProvider::new);

        // common
        pack.addProvider(GlassiasRecipeProvider::new);
        pack.addProvider(GlassiasBlockLootTableProvider::new);
    }
}
