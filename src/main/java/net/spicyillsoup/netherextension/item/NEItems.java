package net.spicyillsoup.netherextension.item;

import com.teamabnormals.blueprint.common.item.BlueprintBoatItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.block.custom.NetherReedBlock;
import net.spicyillsoup.netherextension.item.custom.*;

public class NEItems
{
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, NetherExtension.MOD_ID);

    public static final RegistryObject<Item> BLACK_ASH = ITEMS.register("black_ash",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IGNITE_INGOT = ITEMS.register("ignite_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IGNITE_NUGGET = ITEMS.register("ignite_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STRIDER_BUCKET = ITEMS.register("strider_bucket",
            () -> new StriderBucket(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> RIBS = ITEMS.register("ribs",
            () -> new Item(new Item.Properties().food(NEFoods.RIBS)));
    public static final RegistryObject<Item> COOKED_RIBS = ITEMS.register("cooked_ribs",
            () -> new Item(new Item.Properties().food(NEFoods.COOKED_RIBS)));
    public static final RegistryObject<Item> SHROOMFRUIT = ITEMS.register("shroomfruit",
            () -> new Item(new Item.Properties().food(NEFoods.SHROOMFRUIT)));
    public static final RegistryObject<Item> TWISTED_SHROOMFRUIT = ITEMS.register("twisted_shroomfruit",
            () -> new Item(new Item.Properties().food(NEFoods.TWISTED_SHROOMFRUIT)));
    public static final RegistryObject<Item> INDIGO_SHROOMFRUIT = ITEMS.register("indigo_shroomfruit",
            () -> new Item(new Item.Properties().food(NEFoods.INDIGO_SHROOMFRUIT)));
    public static final RegistryObject<Item> GALLOPEDE_SHELL = ITEMS.register("gallopede_shell",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HOGLIN_TUSK = ITEMS.register("hoglin_tusk",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> WARPED_WART = ITEMS.register("warped_wart",
            () -> new ItemNameBlockItem(NEBlocks.WARPED_WART.get(), new Item.Properties()));
    public static final RegistryObject<Item> WARPED_SPORES = ITEMS.register("warped_spores",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> WITHER_BONE = ITEMS.register("wither_bone",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LIVELY_NETHER_BRICK = ITEMS.register("lively_nether_brick",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NETHER_RUBY = ITEMS.register("nether_ruby",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_PYRITE = ITEMS.register("raw_pyrite",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_INGOT = ITEMS.register("pyrite_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_NUGGET = ITEMS.register("pyrite_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("diamond_pyrite_upgrade_smithing_template",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NETHER_REED = ITEMS.register("nether_reed",
            () -> new NetherReedItem((NetherReedBlock) NEBlocks.NETHER_REED_BLOCK.get(), new Item.Properties(), 6));
    public static final RegistryObject<Item> WITHER_BONE_MEAL = ITEMS.register("wither_bone_meal",
            () -> new WitherBoneMeal(new Item.Properties()));
    public static final RegistryObject<Item> ASHEN_ARROW = ITEMS.register("ashen_arrow",
            () -> new AshenArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> SHROOMJUICE = ITEMS.register("shroomjuice",
            () -> new DrinkableItem(new Item.Properties().food(NEFoods.SHROOMJUICE).stacksTo(16)));
    public static final RegistryObject<Item> TWISTED_SHROOMJUICE = ITEMS.register("twisted_shroomjuice",
            () -> new DrinkableItem(new Item.Properties().food(NEFoods.TWISTED_SHROOMJUICE).stacksTo(16)));
    public static final RegistryObject<Item> INDIGO_SHROOMJUICE = ITEMS.register("indigo_shroomjuice",
            () -> new DrinkableItem(new Item.Properties().food(NEFoods.INDIGO_SHROOMJUICE).stacksTo(16)));
    public static final RegistryObject<Item> GALLOPEDE_SHELL_HELMET = ITEMS.register("gallopede_shell_helmet",
            () -> new ArmorItem(NETiers.NEArmorMaterials.GALLOPEDE, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> RUBY_HELMET = ITEMS.register("ruby_helmet",
            () -> new ArmorItem(NETiers.NEArmorMaterials.NETHER_RUBY, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_CHESTPLATE = ITEMS.register("ruby_chestplate",
            () -> new ArmorItem(NETiers.NEArmorMaterials.NETHER_RUBY, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_LEGGINGS = ITEMS.register("ruby_leggings",
            () -> new ArmorItem(NETiers.NEArmorMaterials.NETHER_RUBY, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_BOOTS = ITEMS.register("ruby_boots",
            () -> new ArmorItem(NETiers.NEArmorMaterials.NETHER_RUBY, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> RUBY_SWORD = ITEMS.register("ruby_sword",
            () -> new SwordItem(NETiers.NEItemTiers.NETHER_RUBY, 4, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_AXE = ITEMS.register("ruby_axe",
            () -> new AxeItem(NETiers.NEItemTiers.NETHER_RUBY, 6.0F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe",
            () -> new PickaxeItem(NETiers.NEItemTiers.NETHER_RUBY, 2, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_SHOVEL = ITEMS.register("ruby_shovel",
            () -> new ShovelItem(NETiers.NEItemTiers.NETHER_RUBY, 2.5F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_HOE = ITEMS.register("ruby_hoe",
            () -> new HoeItem(NETiers.NEItemTiers.NETHER_RUBY, -2, -0.0F, new Item.Properties()));

    public static final RegistryObject<Item> PYRITE_HELMET = ITEMS.register("pyrite_helmet",
            () -> new ArmorItem(NETiers.NEArmorMaterials.PYRITE, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_CHESTPLATE = ITEMS.register("pyrite_chestplate",
            () -> new ArmorItem(NETiers.NEArmorMaterials.PYRITE, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_LEGGINGS = ITEMS.register("pyrite_leggings",
            () -> new ArmorItem(NETiers.NEArmorMaterials.PYRITE, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_BOOTS = ITEMS.register("pyrite_boots",
            () -> new ArmorItem(NETiers.NEArmorMaterials.PYRITE, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> PYRITE_SWORD = ITEMS.register("pyrite_sword",
            () -> new SwordItem(NETiers.NEItemTiers.PYRITE, 4, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_PICKAXE = ITEMS.register("pyrite_pickaxe",
            () -> new PickaxeItem(NETiers.NEItemTiers.PYRITE, 2, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_SHOVEL = ITEMS.register("pyrite_shovel",
            () -> new ShovelItem(NETiers.NEItemTiers.PYRITE, 2.5F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_AXE = ITEMS.register("pyrite_axe",
            () -> new AxeItem(NETiers.NEItemTiers.PYRITE, 7.0F, -3.1F, new Item.Properties()));
    public static final RegistryObject<Item> PYRITE_HOE = ITEMS.register("pyrite_hoe",
            () -> new HoeItem(NETiers.NEItemTiers.PYRITE, -1, -1.0F, new Item.Properties()));

    public static final RegistryObject<Item> DIAMOND_PYRITE_HELMET = ITEMS.register("diamond_pyrite_helmet",
            () -> new ArmorItem(NETiers.NEArmorMaterials.DIAMOND_PYRITE, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_CHESTPLATE = ITEMS.register("diamond_pyrite_chestplate",
            () -> new ArmorItem(NETiers.NEArmorMaterials.DIAMOND_PYRITE, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_LEGGINGS = ITEMS.register("diamond_pyrite_leggings",
            () -> new ArmorItem(NETiers.NEArmorMaterials.DIAMOND_PYRITE, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_BOOTS = ITEMS.register("diamond_pyrite_boots",
            () -> new ArmorItem(NETiers.NEArmorMaterials.DIAMOND_PYRITE, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> DIAMOND_PYRITE_SWORD = ITEMS.register("diamond_pyrite_sword",
            () -> new SwordItem(NETiers.NEItemTiers.DIAMOND_PYRITE, 4, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_PICKAXE = ITEMS.register("diamond_pyrite_pickaxe",
            () -> new PickaxeItem(NETiers.NEItemTiers.DIAMOND_PYRITE, 2, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_SHOVEL = ITEMS.register("diamond_pyrite_shovel",
            () -> new ShovelItem(NETiers.NEItemTiers.DIAMOND_PYRITE, 2.5F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_AXE = ITEMS.register("diamond_pyrite_axe",
            () -> new AxeItem(NETiers.NEItemTiers.DIAMOND_PYRITE, 6.0F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_PYRITE_HOE = ITEMS.register("diamond_pyrite_hoe",
            () -> new HoeItem(NETiers.NEItemTiers.DIAMOND_PYRITE, -2, -0.0F, new Item.Properties()));

    public static final ResourceLocation CHARRED_BOAT_TYPE = new ResourceLocation(NetherExtension.MOD_ID, "charred");

    public static final RegistryObject<Item> CHARRED_BOAT = ITEMS.register("charred_boat",
            () -> new BlueprintBoatItem(false, CHARRED_BOAT_TYPE, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CHARRED_CHEST_BOAT = ITEMS.register("charred_chest_boat",
            () -> new BlueprintBoatItem(true, CHARRED_BOAT_TYPE, new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
