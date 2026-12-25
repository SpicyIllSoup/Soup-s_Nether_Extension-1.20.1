package net.spicyillsoup.netherextension.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;

public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NetherExtension.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MOD_TABS.register("mod_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(NEBlocks.WORLD_CHEST.get()))
                    .title(Component.translatable("creativetab.mod_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(NEItems.BLACK_ASH.get());
                        output.accept(NEItems.ASHEN_ARROW.get());
                        output.accept(NEBlocks.BLACK_ASH_BLOCK.get());

                        output.accept(NEBlocks.ASHEN_NETHER_BRICKS.get());
                        output.accept(NEBlocks.CRACKED_ASHEN_NETHER_BRICKS.get());
                        output.accept(NEBlocks.ASHEN_NETHER_BRICKS_STAIRS.get());
                        output.accept(NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get());
                        output.accept(NEBlocks.ASHEN_NETHER_BRICKS_WALL.get());
                        output.accept(NEBlocks.ASHEN_NETHER_BRICKS_FENCE.get());
                        output.accept(NEBlocks.ASHEN_NETHER_BRICKS_FENCE_GATE.get());
                        output.accept(NEBlocks.CHISELED_ASHEN_NETHER_BRICKS.get());

                        output.accept(NEBlocks.NETHER_BRICKS_FENCE_GATE.get());

                        output.accept(NEBlocks.POLISHED_NETHERRACK.get());
                        output.accept(NEBlocks.POLISHED_NETHERRACK_STAIRS.get());
                        output.accept(NEBlocks.POLISHED_NETHERRACK_SLAB.get());
                        output.accept(NEBlocks.POLISHED_NETHERRACK_WALL.get());
                        output.accept(NEBlocks.CHISELED_POLISHED_NETHERRACK.get());

                        output.accept(NEBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get());
                        output.accept(NEBlocks.CRIMSON_NETHER_BRICKS_FENCE.get());
                        output.accept(NEBlocks.CRIMSON_NETHER_BRICKS_FENCE_GATE.get());
                        output.accept(NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get());

                        output.accept(NEBlocks.WARPED_NETHER_BRICKS.get());
                        output.accept(NEBlocks.CRACKED_WARPED_NETHER_BRICKS.get());
                        output.accept(NEBlocks.WARPED_NETHER_BRICKS_STAIRS.get());
                        output.accept(NEBlocks.WARPED_NETHER_BRICKS_SLAB.get());
                        output.accept(NEBlocks.WARPED_NETHER_BRICKS_WALL.get());
                        output.accept(NEBlocks.WARPED_NETHER_BRICKS_FENCE.get());
                        output.accept(NEBlocks.WARPED_NETHER_BRICKS_FENCE_GATE.get());
                        output.accept(NEBlocks.CHISELED_WARPED_NETHER_BRICKS.get());

                        output.accept(NEBlocks.CHISELED_GLOWSTONE.get());
                        output.accept(NEBlocks.POLISHED_GLOWSTONE.get());
                        output.accept(NEBlocks.CHISELED_POLISHED_GLOWSTONE.get());

                        output.accept(NEBlocks.BOOMSTONE.get());

                        output.accept(NEBlocks.CRIMSON_ROOT_THATCH.get());
                        output.accept(NEBlocks.CRIMSON_ROOT_THATCH_STAIRS.get());
                        output.accept(NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get());

                        output.accept(NEBlocks.WARPED_ROOT_THATCH.get());
                        output.accept(NEBlocks.WARPED_ROOT_THATCH_STAIRS.get());
                        output.accept(NEBlocks.WARPED_ROOT_THATCH_SLAB.get());

                        output.accept(NEBlocks.CRIMSON_NYLIUM_PATH.get());
                        output.accept(NEBlocks.WARPED_NYLIUM_PATH.get());

                        output.accept(NEBlocks.HOLLOW_SHROOMLIGHT.get());
                        output.accept(NEBlocks.SHROOMLAMP.get());
                        output.accept(NEBlocks.SHROOMFRUIT_CRATE.get());
                        output.accept(NEItems.SHROOMFRUIT.get());
                        output.accept(NEItems.SHROOMJUICE.get());
                        output.accept(NEBlocks.SHROOMSTEM.get());

                        output.accept(NEBlocks.TWISTED_SHROOMLIGHT.get());
                        output.accept(NEBlocks.HOLLOW_TWISTED_SHROOMLIGHT.get());
                        output.accept(NEBlocks.TWISTED_SHROOMLAMP.get());
                        output.accept(NEBlocks.TWISTED_SHROOMFRUIT_CRATE.get());
                        output.accept(NEItems.TWISTED_SHROOMFRUIT.get());
                        output.accept(NEItems.TWISTED_SHROOMJUICE.get());
                        output.accept(NEBlocks.TWISTED_SHROOMSTEM.get());

                        output.accept(NEBlocks.IGNITE_ORE.get());
                        output.accept(NEBlocks.RAW_IGNITE.get());
                        output.accept(NEItems.IGNITE_INGOT.get());
                        output.accept(NEItems.IGNITE_NUGGET.get());
                        output.accept(NEBlocks.IGNITE_BLOCK.get());
                        output.accept(NEBlocks.IGNITE_BARS.get());
                        output.accept(NEBlocks.IGNITE_PILLAR.get());
                        output.accept(NEBlocks.IGNITE_TILES.get());
                        output.accept(NEBlocks.CHISELED_IGNITE_TILES.get());

                        output.accept(NEBlocks.HEATED_RAW_IGNITE.get());
                        output.accept(NEBlocks.HEATED_IGNITE_BLOCK.get());
                        output.accept(NEBlocks.HEATED_IGNITE_BARS.get());
                        output.accept(NEBlocks.HEATED_IGNITE_PILLAR.get());
                        output.accept(NEBlocks.HEATED_IGNITE_TILES.get());
                        output.accept(NEBlocks.HEATED_CHISELED_IGNITE_TILES.get());

                        output.accept(NEBlocks.GLOWING_OBSIDIAN.get());

                        output.accept(NEItems.STRIDER_BUCKET.get());

                        output.accept(NEItems.RIBS.get());
                        output.accept(NEItems.COOKED_RIBS.get());
                        output.accept(NEItems.HOGLIN_TUSK.get());

                        output.accept(NEItems.GALLOPEDE_SHELL.get());
                        output.accept(NEItems.GALLOPEDE_SHELL_HELMET.get());

                        output.accept(NEBlocks.WARPED_WART_SACK.get());
                        output.accept(NEItems.WARPED_WART.get());
                        output.accept(NEItems.WARPED_SPORES.get());

                        output.accept(NEItems.WITHER_BONE.get());
                        output.accept(NEItems.WITHER_BONE_MEAL.get());
                        output.accept(NEBlocks.WITHER_BONE_BLOCK.get());

                        output.accept(NEBlocks.CHARRED_PLANKS.get());
                        output.accept(NEBlocks.CHARRED_STAIRS.get());
                        output.accept(NEBlocks.CHARRED_SLAB.get());
                        output.accept(NEBlocks.CHARRED_FENCE.get());
                        output.accept(NEBlocks.CHARRED_FENCE_GATE.get());
                        output.accept(NEBlocks.CHARRED_DOOR.get());
                        output.accept(NEBlocks.CHARRED_TRAPDOOR.get());
                        output.accept(NEBlocks.CHARRED_PRESSURE_PLATE.get());
                        output.accept(NEBlocks.CHARRED_BUTTON.get());
                        output.accept(NEItems.CHARRED_BOAT.get());
                        output.accept(NEItems.CHARRED_CHEST_BOAT.get());
                        output.accept(NEBlocks.CHARRED_SIGN.getFirst().get().asItem());

                        output.accept(NEBlocks.WORLD_CHEST.get());

                        output.accept(NEBlocks.BASALT_FUMAROLE.get());
                        output.accept(NEBlocks.BLACKSTONE_FUMAROLE.get());
                        output.accept(NEBlocks.NETHERRACK_FUMAROLE.get());

                        output.accept(NEBlocks.SOUL_MAGMA.get());

                        output.accept(NEBlocks.SOUL_ROOTS.get());
                        output.accept(NEBlocks.SOUL_SPROUTS.get());
                        output.accept(NEBlocks.SOUL_FERN.get());
                        output.accept(NEBlocks.NETHERRACK_SPROUTS.get());

                        output.accept(NEItems.NETHER_REED.get());

                        output.accept(NEBlocks.EVOL_FUNGUS.get());
                        output.accept(NEBlocks.EVOL_WART_BLOCK.get());
                        output.accept(NEBlocks.INDIGO_SHROOMLIGHT.get());
                        output.accept(NEBlocks.INDIGO_SHROOMSTEM.get());
                        output.accept(NEItems.INDIGO_SHROOMFRUIT.get());
                        output.accept(NEItems.INDIGO_SHROOMJUICE.get());
                        output.accept(NEBlocks.EVOL_STEM.get());
                        output.accept(NEBlocks.EVOL_HYPHAE.get());
                        output.accept(NEBlocks.STRIPPED_EVOL_STEM.get());
                        output.accept(NEBlocks.STRIPPED_EVOL_HYPHAE.get());
                        output.accept(NEBlocks.EVOL_PLANKS.get());
                        output.accept(NEBlocks.EVOL_STAIRS.get());
                        output.accept(NEBlocks.EVOL_SLAB.get());
                        output.accept(NEBlocks.EVOL_FENCE.get());
                        output.accept(NEBlocks.EVOL_FENCE_GATE.get());
                        output.accept(NEBlocks.EVOL_DOOR.get());
                        output.accept(NEBlocks.EVOL_TRAPDOOR.get());
                        output.accept(NEBlocks.EVOL_PRESSURE_PLATE.get());
                        output.accept(NEBlocks.EVOL_BUTTON.get());
                        //output.accept(NEBlocks.EVOL_SIGN.getFirst().get().asItem());
                        //output.accept(NEBlocks.EVOL_HANGING_SIGN.getFirst().get().asItem());
                        output.accept(NEBlocks.EVOL_NYLIUM.get());

                        output.accept(NEBlocks.COBALT_OBSIDIAN.get());
                        //output.accept(NEBlocks.COBALT_NYLIUM.get());
                        //output.accept(NEBlocks.COBALT_WART.get());

                        //output.accept(NEBlocks.GLISTERING_NYLIUM.get());
                        //output.accept(NEBlocks.GLISTERING_WART.get());

                        output.accept(NEBlocks.VERDANT_NYLIUM.get());
                        output.accept(NEBlocks.VERDANT_ROOTS.get());
                        output.accept(NEBlocks.VERDANT_SPROUTS.get());

                        //output.accept(NEBlocks.WITHERED_NYLIUM.get());

                        output.accept(NEBlocks.ELDER_NYLIUM.get());
                        output.accept(NEBlocks.FUNGAL_ROOTS.get());
                        output.accept(NEBlocks.FUNGAL_SPROUTS.get());
                        output.accept(NEBlocks.HANGING_MYCELIUM.get());
                        output.accept(NEBlocks.LONG_HANGING_MYCELIUM.get());
                        output.accept(NEBlocks.BULBOUS_HANGING_MYCELIUM.get());
                        output.accept(NEBlocks.NETHERSHROOOM.get());
                        output.accept(NEBlocks.BROWN_NETHERSHROOOM.get());
                        output.accept(NEBlocks.LIVELY_NETHERRACK.get());
                        output.accept(NEBlocks.LIVELY_QUARTZ_ORE.get());
                        output.accept(NEBlocks.LIVELY_GOLD_ORE.get());
                        output.accept(NEBlocks.POLISHED_LIVELY_NETHERRACK.get());
                        output.accept(NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get());
                        output.accept(NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get());
                        output.accept(NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get());
                        output.accept(NEBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK.get());
                        output.accept(NEItems.LIVELY_NETHER_BRICK.get());

                        output.accept(NEBlocks.LIVELY_NETHER_BRICKS.get());
                        output.accept(NEBlocks.CRACKED_LIVELY_NETHER_BRICKS.get());
                        output.accept(NEBlocks.LIVELY_NETHER_BRICKS_STAIRS.get());
                        output.accept(NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get());
                        output.accept(NEBlocks.LIVELY_NETHER_BRICKS_WALL.get());
                        output.accept(NEBlocks.LIVELY_NETHER_BRICKS_FENCE.get());
                        output.accept(NEBlocks.LIVELY_NETHER_BRICKS_FENCE_GATE.get());
                        output.accept(NEBlocks.CHISELED_LIVELY_NETHER_BRICKS.get());

                        output.accept(NEBlocks.FLESH.get());

                        output.accept(NEBlocks.PYRITE_ORE.get());
                        output.accept(NEBlocks.PYRITE_BLOCK.get());
                        output.accept(NEBlocks.PYRITE_STAIRS.get());
                        output.accept(NEBlocks.PYRITE_SLAB.get());
                        output.accept(NEBlocks.PYRITE_BRICKS.get());
                        output.accept(NEBlocks.PYRITE_BRICK_PILLAR.get());
                        output.accept(NEBlocks.PYRITE_ROOFING.get());
                        output.accept(NEBlocks.PYRITE_ROOFING_STAIRS.get());
                        output.accept(NEBlocks.PYRITE_ROOFING_SLAB.get());
                        output.accept(NEBlocks.PYRITE_LANTERN.get());
                        output.accept(NEBlocks.PYRITE_TILES.get());
                        output.accept(NEBlocks.CHISELED_PYRITE.get());
                        output.accept(NEBlocks.CARVED_PYRITE.get());

                        output.accept(NEItems.RAW_PYRITE.get());
                        output.accept(NEItems.PYRITE_INGOT.get());
                        output.accept(NEItems.PYRITE_NUGGET.get());
                        output.accept(NEItems.PYRITE_SWORD.get());
                        output.accept(NEItems.PYRITE_PICKAXE.get());
                        output.accept(NEItems.PYRITE_AXE.get());
                        output.accept(NEItems.PYRITE_SHOVEL.get());
                        output.accept(NEItems.PYRITE_HOE.get());
                        output.accept(NEItems.PYRITE_HELMET.get());
                        output.accept(NEItems.PYRITE_CHESTPLATE.get());
                        output.accept(NEItems.PYRITE_LEGGINGS.get());
                        output.accept(NEItems.PYRITE_BOOTS.get());
                        output.accept(NEItems.DIAMOND_PYRITE_UPGRADE_SMITHING_TEMPLATE.get());
                        output.accept(NEItems.DIAMOND_PYRITE_SWORD.get());
                        output.accept(NEItems.DIAMOND_PYRITE_PICKAXE.get());
                        output.accept(NEItems.DIAMOND_PYRITE_AXE.get());
                        output.accept(NEItems.DIAMOND_PYRITE_SHOVEL.get());
                        output.accept(NEItems.DIAMOND_PYRITE_HOE.get());
                        output.accept(NEItems.DIAMOND_PYRITE_HELMET.get());
                        output.accept(NEItems.DIAMOND_PYRITE_CHESTPLATE.get());
                        output.accept(NEItems.DIAMOND_PYRITE_LEGGINGS.get());
                        output.accept(NEItems.DIAMOND_PYRITE_BOOTS.get());

                        output.accept(NEBlocks.NETHER_RUBY_ORE.get());
                        output.accept(NEBlocks.NETHER_RUBY_BLOCK.get());
                        output.accept(NEItems.NETHER_RUBY.get());
                        output.accept(NEItems.RUBY_SWORD.get());
                        output.accept(NEItems.RUBY_PICKAXE.get());
                        output.accept(NEItems.RUBY_AXE.get());
                        output.accept(NEItems.RUBY_SHOVEL.get());
                        output.accept(NEItems.RUBY_HOE.get());
                        output.accept(NEItems.RUBY_HELMET.get());
                        output.accept(NEItems.RUBY_CHESTPLATE.get());
                        output.accept(NEItems.RUBY_LEGGINGS.get());
                        output.accept(NEItems.RUBY_BOOTS.get());
                    }))
                    .build());
    public static void register (IEventBus eventBus)
    {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
