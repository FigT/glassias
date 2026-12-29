package us.figt.client.datagen.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import us.figt.blocks.GlassiasBlocks;
import us.figt.blocks.impl.GlassVerticalSlabBlock;

import java.util.concurrent.CompletableFuture;

public class GlassiasBlockLootTableProvider extends FabricBlockLootSubProvider {

    public GlassiasBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(GlassiasBlocks.GLASS_STAIRS);

        add(GlassiasBlocks.GLASS_SLAB, slab());
        add(GlassiasBlocks.GLASS_VERTICAL_SLAB, verticalSlab());
    }

    private LootTable.Builder verticalSlab() {
        LootPool.Builder pool = createSlabLootPool(GlassiasBlocks.GLASS_VERTICAL_SLAB, StatePropertiesPredicate.Builder
                .properties()
                .hasProperty(GlassVerticalSlabBlock.SINGLE, false)
        );

        return LootTable.lootTable().withPool(pool);
    }

    private LootTable.Builder slab() {
        LootPool.Builder pool = createSlabLootPool(GlassiasBlocks.GLASS_SLAB, StatePropertiesPredicate.Builder
                .properties()
                .hasProperty(SlabBlock.TYPE, SlabType.DOUBLE)
        );

        return LootTable.lootTable().withPool(pool);
    }

    private LootPool.Builder createSlabLootPool(Block block, StatePropertiesPredicate.Builder predicate) {
        LootItemCondition.Builder matchBlock = MatchBlock.blockMatches(
                this.blocks,
                block,
                predicate);


        return LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(this.applyExplosionDecay(block, LootItem.lootTableItem(block)
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2))
                                .when(matchBlock)
                        )));
    }
}
