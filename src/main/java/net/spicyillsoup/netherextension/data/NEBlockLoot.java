package net.spicyillsoup.netherextension.data;

import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.block.custom.HangingWartBlock;
import net.spicyillsoup.netherextension.item.NEItems;

import java.util.Set;

public class NEBlockLoot extends BlockLootSubProvider {

    public NEBlockLoot() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        add(NEBlocks.CRIMSON_NYLIUM_PATH.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(NEBlocks.WARPED_NYLIUM_PATH.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(NEBlocks.EVOL_NYLIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(NEBlocks.COBALT_NYLIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.BLACKSTONE));
        add(NEBlocks.GLISTERING_NYLIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(NEBlocks.ELDER_NYLIUM.get(), block -> createSingleItemTableWithSilkTouch(block, NEBlocks.LIVELY_NETHERRACK.get()));
        add(NEBlocks.VERDANT_NYLIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));
        add(NEBlocks.WITHERED_NYLIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.NETHERRACK));

        add(NEBlocks.WORLD_CHEST.get(), block -> createSingleItemTableWithSilkTouch(block, Items.CRYING_OBSIDIAN, ConstantValue.exactly(8.0F)));

        add((NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get()), block -> createSlabItemTable(NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get()));
        add((NEBlocks.WARPED_NETHER_BRICKS_SLAB.get()), block -> createSlabItemTable(NEBlocks.WARPED_NETHER_BRICKS_SLAB.get()));
        add((NEBlocks.POLISHED_NETHERRACK_SLAB.get()), block -> createSlabItemTable(NEBlocks.POLISHED_NETHERRACK_SLAB.get()));
        add((NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get()), block -> createSlabItemTable(NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get()));
        add((NEBlocks.WARPED_ROOT_THATCH_SLAB.get()), block -> createSlabItemTable(NEBlocks.WARPED_ROOT_THATCH_SLAB.get()));
        add((NEBlocks.CHARRED_SLAB.get()), block -> createSlabItemTable(NEBlocks.CHARRED_SLAB.get()));
        add((NEBlocks.EVOL_SLAB.get()), block -> createSlabItemTable(NEBlocks.CHARRED_SLAB.get()));
        add((NEBlocks.PYRITE_SLAB.get()), block -> createSlabItemTable(NEBlocks.PYRITE_SLAB.get()));
        add((NEBlocks.PYRITE_ROOFING_SLAB.get()), block -> createSlabItemTable(NEBlocks.PYRITE_ROOFING_SLAB.get()));

        add(NEBlocks.CHARRED_DOOR.get(), this::createDoorTable);
        add(NEBlocks.EVOL_DOOR.get(), this::createDoorTable);

        LootItemCondition.Builder hasShears = MatchTool.toolMatches(ItemPredicate.Builder.item().of(Tags.Items.SHEARS));

        dropWhenSilkTouch(NEBlocks.NETHERRACK_SPROUTS.get());

        add(NEBlocks.SHROOMSTEM.get(), block -> createSelfDropDispatchTable(block, hasShears,
                LootItem.lootTableItem(NEItems.SHROOMFRUIT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))));
        add(NEBlocks.TWISTED_SHROOMSTEM.get(), block -> createSelfDropDispatchTable(block, hasShears,
                LootItem.lootTableItem(NEItems.TWISTED_SHROOMFRUIT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))));
        add(NEBlocks.INDIGO_SHROOMSTEM.get(), block -> createSelfDropDispatchTable(block, hasShears,
                LootItem.lootTableItem(NEItems.INDIGO_SHROOMFRUIT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))));

        add(NEBlocks.WARPED_WART.get(), block -> {
            LootItemCondition.Builder mature = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                    .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HangingWartBlock.AGE, 3));
            return LootTable.lootTable().withPool(applyExplosionDecay(block, LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1.0F))
                    .add(LootItem.lootTableItem(NEItems.WARPED_WART.get())
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F)).when(mature))
                            .apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE).when(mature)))));
        });

        add(NEBlocks.IGNITE_ORE.get(),
                block -> createOreDrop(NEBlocks.IGNITE_ORE.get(), NEItems.IGNITE_NUGGET.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))));

        add(NEBlocks.PYRITE_ORE.get(), block -> createOreDrop(NEBlocks.PYRITE_ORE.get(), NEItems.RAW_PYRITE.get()));
        add(NEBlocks.NETHER_RUBY_ORE.get(), block -> createOreDrop(NEBlocks.NETHER_RUBY_ORE.get(), NEItems.NETHER_RUBY.get()));
        add(NEBlocks.LIVELY_QUARTZ_ORE.get(), block -> createOreDrop(NEBlocks.LIVELY_QUARTZ_ORE.get(), Items.QUARTZ));

        add(NEBlocks.LIVELY_GOLD_ORE.get(),
                block -> createOreDrop(NEBlocks.LIVELY_GOLD_ORE.get(), Items.GOLD_NUGGET)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 6.0F))));

        Set<Block> special = Set.of(
                NEBlocks.CRIMSON_NYLIUM_PATH.get(),
                NEBlocks.SHROOMSTEM.get(),
                NEBlocks.WARPED_NYLIUM_PATH.get(),
                NEBlocks.TWISTED_SHROOMSTEM.get(),
                NEBlocks.INDIGO_SHROOMSTEM.get(),
                NEBlocks.EVOL_NYLIUM.get(),
                NEBlocks.WORLD_CHEST.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                NEBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                NEBlocks.WARPED_WART.get(),
                NEBlocks.POLISHED_NETHERRACK_SLAB.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                NEBlocks.CHARRED_SLAB.get(),
                NEBlocks.CHARRED_DOOR.get(),
                NEBlocks.EVOL_DOOR.get(),
                NEBlocks.EVOL_SLAB.get(),
                NEBlocks.CHARRED_SIGN.getSecond().get(),
                NEBlocks.CHARRED_HANGING_SIGN.getSecond().get(),
                NEBlocks.PYRITE_SLAB.get(),
                NEBlocks.PYRITE_ROOFING_SLAB.get(),
                NEBlocks.IGNITE_ORE.get(),
                NEBlocks.PYRITE_ORE.get(),
                NEBlocks.NETHER_RUBY_ORE.get(),
                NEBlocks.LIVELY_GOLD_ORE.get(),
                NEBlocks.LIVELY_QUARTZ_ORE.get(),
                NEBlocks.COBALT_NYLIUM.get(),
                NEBlocks.GLISTERING_NYLIUM.get(),
                NEBlocks.ELDER_NYLIUM.get(),
                NEBlocks.VERDANT_NYLIUM.get(),
                NEBlocks.WITHERED_NYLIUM.get());
        for (RegistryObject<Block> entry : NEBlocks.BLOCKS.getEntries()) {
            if (!special.contains(entry.get())) {
                dropSelf(entry.get());
            }
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return NEBlocks.BLOCKS.getEntries().stream().<Block>map(RegistryObject::get)::iterator;
    }
}
