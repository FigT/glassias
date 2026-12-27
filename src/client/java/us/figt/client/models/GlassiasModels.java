package us.figt.client.models;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import us.figt.Glassias;
import us.figt.blocks.impl.GlassVerticalSlabBlock;

import java.util.Optional;

public class GlassiasModels {

    public static final ModelTemplate VERTICAL_SLAB = new ModelTemplate(
            Optional.of(Glassias.id("block/vertical_slab_template")
            ),

            Optional.empty(),
            TextureSlot.BOTTOM,
            TextureSlot.TOP,
            TextureSlot.SIDE);

    public static BlockModelDefinitionGenerator createVerticalSlabBlockStates(Block vertSlabBlock, Identifier vertSlabId, Identifier fullBlockId) {
        MultiVariant vertSlabModel = BlockModelGenerators.plainVariant(vertSlabId);
        MultiVariant fullBlockModel = BlockModelGenerators.plainVariant(fullBlockId);
        return MultiVariantGenerator.dispatch(vertSlabBlock)
                .with(PropertyDispatch.initial(GlassVerticalSlabBlock.FACING, GlassVerticalSlabBlock.SINGLE)
                        .select(Direction.NORTH, true, vertSlabModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.EAST, true, vertSlabModel.with(BlockModelGenerators.UV_LOCK).with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.SOUTH, true, vertSlabModel.with(BlockModelGenerators.UV_LOCK).with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.WEST, true, vertSlabModel.with(BlockModelGenerators.UV_LOCK).with(BlockModelGenerators.Y_ROT_270))
                        .select(Direction.NORTH, false, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.EAST, false, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.SOUTH, false, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.WEST, false, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.UP, false, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.DOWN, false, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.UP, true, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                        .select(Direction.DOWN, true, fullBlockModel.with(BlockModelGenerators.UV_LOCK))
                );
    }


}
