package us.figt.blocks;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import us.figt.Glassias;
import us.figt.blocks.impl.GlassSlabBlock;
import us.figt.blocks.impl.GlassStairsBlock;
import us.figt.blocks.impl.GlassVerticalSlabBlock;

import java.util.function.Function;

public class GlassiasBlocks {

    public static final BlockItemId GLASS_STAIRS_ID = createItemId(Glassias.id("glass_stairs"));
    public static final Block GLASS_STAIRS = register(
            GLASS_STAIRS_ID,
            GlassStairsBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
    );

    public static final BlockItemId GLASS_SLAB_ID = createItemId(Glassias.id("glass_slab"));
    public static final Block GLASS_SLAB = register(
            GLASS_SLAB_ID,
            GlassSlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS));

    public static final BlockItemId GLASS_VERTICAL_SLAB_ID = createItemId(Glassias.id("glass_vertical_slab"));
    public static final Block GLASS_VERTICAL_SLAB = register(
            GLASS_VERTICAL_SLAB_ID,
            GlassVerticalSlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS));

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(tab -> {
            tab.accept(GLASS_STAIRS.asItem());
            tab.accept(GLASS_SLAB.asItem());
            tab.accept(GLASS_VERTICAL_SLAB.asItem());
        });
    }

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = register(id.block(), blockFactory, properties);

        // Create the block item instance
        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    private static BlockItemId createItemId(Identifier id) {
        return BlockItemId.create(id, id);
    }
}
