package net.spicyillsoup.netherextension.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintLanguageProvider;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.item.NEItems;

public class NELanguageProvider extends BlueprintLanguageProvider {

    public NELanguageProvider(PackOutput output, String modId) {
        super(output, modId);
    }

    @Override
    protected void addTranslations() {
        add(
                NEBlocks.BLACK_ASH_BLOCK.get(),
                NEBlocks.ASHEN_NETHER_BRICKS.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_WALL.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_FENCE.get(),
                NEBlocks.ASHEN_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.CHISELED_ASHEN_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_ASHEN_NETHER_BRICKS.get(),
                NEBlocks.CRIMSON_NETHER_BRICKS_FENCE.get(),
                NEBlocks.CRIMSON_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get(),
                NEBlocks.WARPED_NETHER_BRICKS.get(),
                NEBlocks.WARPED_NETHER_BRICKS_FENCE.get(),
                NEBlocks.WARPED_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.WARPED_NETHER_BRICKS_SLAB.get(),
                NEBlocks.WARPED_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.WARPED_NETHER_BRICKS_WALL.get(),
                NEBlocks.CHISELED_WARPED_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_WARPED_NETHER_BRICKS.get(),
                NEBlocks.LIVELY_NETHER_BRICKS.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_FENCE.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_FENCE_GATE.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_STAIRS.get(),
                NEBlocks.LIVELY_NETHER_BRICKS_WALL.get(),
                NEBlocks.CHISELED_LIVELY_NETHER_BRICKS.get(),
                NEBlocks.CRACKED_LIVELY_NETHER_BRICKS.get(),
                NEBlocks.BOOMSTONE.get(),
                NEBlocks.POLISHED_NETHERRACK.get(),
                NEBlocks.POLISHED_NETHERRACK_STAIRS.get(),
                NEBlocks.POLISHED_NETHERRACK_SLAB.get(),
                NEBlocks.POLISHED_NETHERRACK_WALL.get(),
                NEBlocks.CHISELED_POLISHED_NETHERRACK.get(),
                NEBlocks.LIVELY_NETHERRACK.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(),
                NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(),
                NEBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK.get(),
                NEBlocks.CHISELED_GLOWSTONE.get(),
                NEBlocks.POLISHED_GLOWSTONE.get(),
                NEBlocks.CHISELED_POLISHED_GLOWSTONE.get(),
                NEBlocks.UMBRAL_WART_BLOCK.get(),
                NEBlocks.UMBRAL_NYLIUM.get(),
                NEBlocks.ELDER_NYLIUM.get(),
                NEBlocks.TWISTED_SHROOMLIGHT.get(),
                NEBlocks.TWISTED_SHROOMFRUIT_CRATE.get(),
                NEBlocks.HOLLOW_SHROOMLIGHT.get(),
                NEBlocks.SHROOMFRUIT_CRATE.get(),
                NEBlocks.SHROOMLAMP.get(),
                NEBlocks.SHROOMSTEM.get(),
                NEBlocks.TWISTED_SHROOMLAMP.get(),
                NEBlocks.TWISTED_SHROOMSTEM.get(),
                NEBlocks.IGNITE_ORE.get(),
                NEBlocks.RAW_IGNITE.get(),
                NEBlocks.IGNITE_BLOCK.get(),
                NEBlocks.IGNITE_PILLAR.get(),
                NEBlocks.IGNITE_TILES.get(),
                NEBlocks.IGNITE_BARS.get(),
                NEBlocks.CHISELED_IGNITE_TILES.get(),
                NEBlocks.HEATED_RAW_IGNITE.get(),
                NEBlocks.HEATED_IGNITE_BLOCK.get(),
                NEBlocks.HEATED_IGNITE_PILLAR.get(),
                NEBlocks.HEATED_IGNITE_TILES.get(),
                NEBlocks.HEATED_IGNITE_BARS.get(),
                NEBlocks.HEATED_CHISELED_IGNITE_TILES.get(),
                NEBlocks.GLOWING_OBSIDIAN.get(),
                NEBlocks.COBALT_OBSIDIAN.get(),
                NEBlocks.CHARRED_PLANKS.get(),
                NEBlocks.CHARRED_STAIRS.get(),
                NEBlocks.CHARRED_SLAB.get(),
                NEBlocks.CHARRED_FENCE.get(),
                NEBlocks.CHARRED_FENCE_GATE.get(),
                NEBlocks.CHARRED_BUTTON.get(),
                NEBlocks.CHARRED_PRESSURE_PLATE.get(),
                NEBlocks.CHARRED_DOOR.get(),
                NEBlocks.CHARRED_TRAPDOOR.get(),
                NEBlocks.CHARRED_SIGN.getFirst().get(),
                NEBlocks.CHARRED_HANGING_SIGN.getFirst().get(),
                NEBlocks.WITHER_BONE_BLOCK.get(),
                NEBlocks.CRIMSON_NYLIUM_PATH.get(),
                NEBlocks.WARPED_NYLIUM_PATH.get(),
                NEBlocks.WORLD_CHEST.get(),
                NEBlocks.CRIMSON_ROOT_THATCH.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_STAIRS.get(),
                NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get(),
                NEBlocks.WARPED_ROOT_THATCH.get(),
                NEBlocks.WARPED_ROOT_THATCH_STAIRS.get(),
                NEBlocks.WARPED_ROOT_THATCH_SLAB.get(),
                NEBlocks.BASALT_FUMAROLE.get(),
                NEBlocks.BLACKSTONE_FUMAROLE.get(),
                NEBlocks.NETHERRACK_FUMAROLE.get(),
                NEBlocks.FLESH.get(),
                NEBlocks.WARPED_WART_SACK.get(),
                NEBlocks.WARPED_WART.get());

        add(
                NEItems.BLACK_ASH.get(),
                NEItems.LIVELY_NETHER_BRICK.get(),
                NEItems.IGNITE_INGOT.get(),
                NEItems.IGNITE_NUGGET.get(),
                NEItems.STRIDER_BUCKET.get(),
                NEItems.RIBS.get(),
                NEItems.COOKED_RIBS.get(),
                NEItems.SHROOMFRUIT.get(),
                NEItems.SHROOMJUICE.get(),
                NEItems.TWISTED_SHROOMFRUIT.get(),
                NEItems.TWISTED_SHROOMJUICE.get(),
                NEItems.GALLOPEDE_SHELL.get(),
                NEItems.GALLOPEDE_SHELL_HELMET.get(),
                NEItems.HOGLIN_TUSK.get(),
                NEItems.WARPED_WART.get(),
                NEItems.WARPED_SPORES.get(),
                NEItems.WITHER_BONE.get(),
                NEItems.WITHER_BONE_MEAL.get(),
                NEItems.RAW_PYRITE.get(),
                NEItems.PYRITE_INGOT.get(),
                NEItems.PYRITE_NUGGET.get(),
                NEItems.DIAMOND_PYRITE_UPGRADE_SMITHING_TEMPLATE.get(),
                NEItems.NETHER_RUBY.get(),
                NEItems.RUBY_SWORD.get(),
                NEItems.RUBY_PICKAXE.get(),
                NEItems.RUBY_AXE.get(),
                NEItems.RUBY_SHOVEL.get(),
                NEItems.RUBY_HOE.get(),
                NEItems.RUBY_HELMET.get(),
                NEItems.RUBY_CHESTPLATE.get(),
                NEItems.RUBY_LEGGINGS.get(),
                NEItems.RUBY_BOOTS.get(),
                NEItems.PYRITE_SWORD.get(),
                NEItems.PYRITE_PICKAXE.get(),
                NEItems.PYRITE_SHOVEL.get(),
                NEItems.PYRITE_AXE.get(),
                NEItems.PYRITE_HOE.get(),
                NEItems.PYRITE_HELMET.get(),
                NEItems.PYRITE_CHESTPLATE.get(),
                NEItems.PYRITE_LEGGINGS.get(),
                NEItems.PYRITE_BOOTS.get(),
                NEItems.DIAMOND_PYRITE_SWORD.get(),
                NEItems.DIAMOND_PYRITE_PICKAXE.get(),
                NEItems.DIAMOND_PYRITE_SHOVEL.get(),
                NEItems.DIAMOND_PYRITE_AXE.get(),
                NEItems.DIAMOND_PYRITE_HOE.get(),
                NEItems.DIAMOND_PYRITE_HELMET.get(),
                NEItems.DIAMOND_PYRITE_CHESTPLATE.get(),
                NEItems.DIAMOND_PYRITE_LEGGINGS.get(),
                NEItems.DIAMOND_PYRITE_BOOTS.get(),
                NEItems.CHARRED_BOAT.get(),
                NEItems.ASHEN_ARROW.get());

        addBlock(NEBlocks.HOLLOW_TWISTED_SHROOMLIGHT, "Twisted Hollow Shroomlight");
        addItem(NEItems.CHARRED_CHEST_BOAT, "Charred Boat With Chest");



        add("effect.soupworld.infested", "Infested");
        add("item.minecraft.potion.effect.infested", "Potion of Infested");
        add("item.minecraft.splash_potion.effect.infested", "Splash Potion of Infested");
        add("item.minecraft.lingering_potion.effect.infested", "Lingering Potion of Infested");
        add("item.minecraft.tipped_arrow.effect.infested", "Arrow of Infested");

        add("container.soupworld.world_chest", "World Chest");

        add("creativetab.mod_tab", "Soup's World");
    }
}
