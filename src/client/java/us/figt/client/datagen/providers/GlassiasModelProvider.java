package us.figt.client.datagen.providers;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;
import us.figt.blocks.GlassiasBlocks;
import us.figt.client.models.GlassiasModels;

public class GlassiasModelProvider extends FabricModelProvider {

    public GlassiasModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockModelGenerators) {
        TextureMapping glassMapping = TextureMapping.cube(Blocks.GLASS);

        generateGlassStairs(glassMapping, blockModelGenerators);
        generateGlassSlab(glassMapping, blockModelGenerators);
        generateGlassVerticalSlab(glassMapping, blockModelGenerators);
    }



    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerators) {

    }

    @Override
    public @NonNull String getName() {
        return "GlassiasModelProvider";
    }


    private void generateGlassStairs(TextureMapping glassMapping, BlockModelGenerators blockModelGenerators) {
        MultiVariant inner = BlockModelGenerators.plainVariant(
                ModelTemplates.STAIRS_INNER.create(
                        GlassiasBlocks.GLASS_STAIRS,
                        glassMapping,
                        blockModelGenerators.modelOutput
                ));
        MultiVariant straight = BlockModelGenerators.plainVariant(
                ModelTemplates.STAIRS_STRAIGHT.create(
                        GlassiasBlocks.GLASS_STAIRS,
                        glassMapping,
                        blockModelGenerators.modelOutput
                ));
        MultiVariant outer = BlockModelGenerators.plainVariant(
                ModelTemplates.STAIRS_OUTER.create(
                        GlassiasBlocks.GLASS_STAIRS,
                        glassMapping,
                        blockModelGenerators.modelOutput
                ));

        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createStairs(
                GlassiasBlocks.GLASS_STAIRS,
                inner,
                straight,
                outer
        ));
    }

    private void generateGlassSlab(TextureMapping glassMapping, BlockModelGenerators blockModelGenerators) {
        MultiVariant bottom = BlockModelGenerators.plainVariant(
                ModelTemplates.SLAB_BOTTOM.create(
                        GlassiasBlocks.GLASS_SLAB,
                        glassMapping,
                        blockModelGenerators.modelOutput
                ));
        MultiVariant top = BlockModelGenerators.plainVariant(
                ModelTemplates.SLAB_TOP.create(
                        GlassiasBlocks.GLASS_SLAB,
                        glassMapping,
                        blockModelGenerators.modelOutput
                ));
        MultiVariant doubleSlab = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.getDefaultModelLocation(Blocks.GLASS));

        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSlab(
                GlassiasBlocks.GLASS_SLAB,
                bottom,
                top,
                doubleSlab
        ));
    }

    private void generateGlassVerticalSlab(TextureMapping glassMapping, BlockModelGenerators blockModelGenerators) {
        Identifier slabModel = GlassiasModels.VERTICAL_SLAB.create(
                GlassiasBlocks.GLASS_VERTICAL_SLAB,
                glassMapping,
                blockModelGenerators.modelOutput
        );
        Identifier fullBlockModel = ModelLocationUtils.getModelLocation(Blocks.GLASS);


        blockModelGenerators.blockStateOutput.accept(GlassiasModels.createVerticalSlabBlockStates(
                GlassiasBlocks.GLASS_VERTICAL_SLAB,
                slabModel,
                fullBlockModel)
        );

        blockModelGenerators.registerSimpleItemModel(
                GlassiasBlocks.GLASS_VERTICAL_SLAB,
                slabModel
        );
    }
}
