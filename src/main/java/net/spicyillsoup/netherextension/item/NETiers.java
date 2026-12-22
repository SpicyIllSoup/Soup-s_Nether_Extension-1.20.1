package net.spicyillsoup.netherextension.item;

import com.teamabnormals.blueprint.core.api.BlueprintArmorMaterial;
import com.teamabnormals.blueprint.core.api.BlueprintItemTier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.spicyillsoup.netherextension.NetherExtension;

public class NETiers {
    public static class NEArmorMaterials {
        public static final ArmorMaterial GALLOPEDE = new BlueprintArmorMaterial(
                new ResourceLocation(NetherExtension.MOD_ID, "gallopede"), 25,
                new int[]{2, 6, 4, 5}, 10, () -> SoundEvents.ARMOR_EQUIP_TURTLE,
                1.0F, 1.0F, () -> Ingredient.of(NEItems.GALLOPEDE_SHELL.get()));
        public static final ArmorMaterial NETHER_RUBY = new BlueprintArmorMaterial(
                new ResourceLocation(NetherExtension.MOD_ID, "nether_ruby"), 33,
                new int[]{3, 6, 6, 5}, 15, () -> SoundEvents.ARMOR_EQUIP_DIAMOND,
                1.0F, 0.0F, () -> Ingredient.of(NEItems.NETHER_RUBY.get()));
        public static final ArmorMaterial DIAMOND_PYRITE = new BlueprintArmorMaterial(
                new ResourceLocation(NetherExtension.MOD_ID, "diamond_pyrite"), 33,
                new int[]{3, 6, 6, 5}, 13, () -> SoundEvents.ARMOR_EQUIP_NETHERITE,
                1.0F, 0.1F, () -> Ingredient.of(NEItems.PYRITE_INGOT.get(), Items.DIAMOND));
        public static final ArmorMaterial PYRITE = new BlueprintArmorMaterial(
                new ResourceLocation(NetherExtension.MOD_ID, "pyrite"), 15,
                new int[]{2, 4, 5, 3}, 15, () -> SoundEvents.ARMOR_EQUIP_IRON,
                0.0F, 0.0F, () -> Ingredient.of(NEItems.PYRITE_INGOT.get()));
    }
    public static class NEItemTiers {
        public static final Tier NETHER_RUBY = new BlueprintItemTier(3, 1561, 9.0F, 2.0F, 15,
                () -> Ingredient.of(NEItems.NETHER_RUBY.get()));
        public static final Tier PYRITE = new BlueprintItemTier(2, 256, 9.0F, 1.0F, 18,
                () -> Ingredient.of(NEItems.PYRITE_INGOT.get()));
        public static final Tier DIAMOND_PYRITE = new BlueprintItemTier(3, 781, 9.0F, 2.0F, 23,
                () -> Ingredient.of(NEItems.PYRITE_INGOT.get(), Items.DIAMOND));
    }
}
