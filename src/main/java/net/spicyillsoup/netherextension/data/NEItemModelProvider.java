package net.spicyillsoup.netherextension.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.item.NEItems;

import java.util.LinkedHashMap;
import java.util.List;

public class NEItemModelProvider extends BlueprintItemModelProvider {

    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    public NEItemModelProvider(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    protected void registerModels() {
        for (RegistryObject<Item> item : List.of(
                NEItems.BLACK_ASH,
                NEItems.IGNITE_INGOT,
                NEItems.IGNITE_NUGGET,
                NEItems.STRIDER_BUCKET,
                NEItems.RIBS,
                NEItems.COOKED_RIBS,
                NEItems.SHROOMFRUIT,
                NEItems.SHROOMJUICE,
                NEItems.TWISTED_SHROOMFRUIT,
                NEItems.TWISTED_SHROOMJUICE,
                NEItems.INDIGO_SHROOMFRUIT,
                NEItems.INDIGO_SHROOMJUICE,
                NEItems.GALLOPEDE_SHELL,
                NEItems.HOGLIN_TUSK,
                NEItems.WARPED_WART,
                NEItems.WARPED_SPORES,
                NEItems.WITHER_BONE,
                NEItems.WITHER_BONE_MEAL,
                NEItems.ASHEN_ARROW,
                NEItems.LIVELY_NETHER_BRICK,
                NEItems.RAW_PYRITE,
                NEItems.PYRITE_INGOT,
                NEItems.PYRITE_NUGGET,
                NEItems.DIAMOND_PYRITE_UPGRADE_SMITHING_TEMPLATE,
                NEItems.NETHER_RUBY,
                NEItems.CHARRED_CHEST_BOAT,
                NEItems.CHARRED_BOAT)) {
            String name = item.getId().getPath();
            withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("item/" + name));
        }

        FenceItem(NEBlocks.ASHEN_NETHER_BRICKS_FENCE, NEBlocks.ASHEN_NETHER_BRICKS);
        FenceItem(NEBlocks.WARPED_NETHER_BRICKS_FENCE, NEBlocks.WARPED_NETHER_BRICKS);
        FenceItem(NEBlocks.LIVELY_NETHER_BRICKS_FENCE, NEBlocks.LIVELY_NETHER_BRICKS);
        FenceItem(NEBlocks.CHARRED_FENCE, NEBlocks.CHARRED_PLANKS);
        FenceItem(NEBlocks.EVOL_FENCE, NEBlocks.EVOL_PLANKS);

        ButtonItem(NEBlocks.CHARRED_BUTTON, NEBlocks.CHARRED_PLANKS);
        ButtonItem(NEBlocks.EVOL_BUTTON, NEBlocks.EVOL_PLANKS);

        trimmedArmorItem(NEItems.GALLOPEDE_SHELL_HELMET);
        trimmedArmorItem(NEItems.RUBY_HELMET);
        trimmedArmorItem(NEItems.RUBY_CHESTPLATE);
        trimmedArmorItem(NEItems.RUBY_LEGGINGS);
        trimmedArmorItem(NEItems.RUBY_BOOTS);
        trimmedArmorItem(NEItems.PYRITE_HELMET);
        trimmedArmorItem(NEItems.PYRITE_CHESTPLATE);
        trimmedArmorItem(NEItems.PYRITE_LEGGINGS);
        trimmedArmorItem(NEItems.PYRITE_BOOTS);
        trimmedArmorItem(NEItems.DIAMOND_PYRITE_HELMET);
        trimmedArmorItem(NEItems.DIAMOND_PYRITE_CHESTPLATE);
        trimmedArmorItem(NEItems.DIAMOND_PYRITE_LEGGINGS);
        trimmedArmorItem(NEItems.DIAMOND_PYRITE_BOOTS);

        handheldItem(NEItems.RUBY_SWORD);
        handheldItem(NEItems.RUBY_PICKAXE);
        handheldItem(NEItems.RUBY_AXE);
        handheldItem(NEItems.RUBY_SHOVEL);
        handheldItem(NEItems.RUBY_HOE);

        handheldItem(NEItems.PYRITE_SWORD);
        handheldItem(NEItems.PYRITE_PICKAXE);
        handheldItem(NEItems.PYRITE_SHOVEL);
        handheldItem(NEItems.PYRITE_AXE);
        handheldItem(NEItems.PYRITE_HOE);

        handheldItem(NEItems.DIAMOND_PYRITE_SWORD);
        handheldItem(NEItems.DIAMOND_PYRITE_PICKAXE);
        handheldItem(NEItems.DIAMOND_PYRITE_SHOVEL);
        handheldItem(NEItems.DIAMOND_PYRITE_AXE);
        handheldItem(NEItems.DIAMOND_PYRITE_HOE);

        handheldItem(NEItems.NETHER_REED);

        for (String name : List.of("charred_door")) {
            withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("item/" + name));
        }
        for (String name : List.of("evol_door")) {
            withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("item/" + name));
        }

        getBuilder("world_chest")
                .parent(new ModelFile.UncheckedModelFile("builtin/entity"))
                .guiLight(BlockModel.GuiLight.FRONT)
                .transforms()
                    .transform(ItemDisplayContext.GUI)
                        .rotation(30, 45, 0).translation(0, 0, 0).scale(0.625F, 0.625F, 0.625F).end()
                    .transform(ItemDisplayContext.GROUND)
                        .rotation(0, 0, 0).translation(0, 3, 0).scale(0.25F, 0.25F, 0.25F).end()
                    .transform(ItemDisplayContext.HEAD)
                        .rotation(0, 180, 0).translation(0, 0, 0).scale(1, 1, 1).end()
                    .transform(ItemDisplayContext.FIXED)
                        .rotation(0, 180, 0).translation(0, 0, 0).scale(0.5F, 0.5F, 0.5F).end()
                    .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                        .rotation(75, 315, 0).translation(0, 2.5F, 0).scale(0.375F, 0.375F, 0.375F).end()
                    .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                        .rotation(0, 315, 0).translation(0, 0, 0).scale(0.4F, 0.4F, 0.4F).end()
                .end();
    }
    public void FenceItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock){
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", new ResourceLocation(NetherExtension.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void ButtonItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock){
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture", new ResourceLocation(NetherExtension.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    private void trimmedArmorItem(RegistryObject<Item> itemRegistryObject) {
        final String MOD_ID = NetherExtension.MOD_ID; // Change this to your mod id

        if(itemRegistryObject.get() instanceof ArmorItem armorItem) {
            trimMaterials.entrySet().forEach(entry -> {

                ResourceKey<TrimMaterial> trimMaterial = entry.getKey();
                float trimValue = entry.getValue();

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String armorItemPath = "item/" + armorItem;
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = new ResourceLocation(MOD_ID, armorItemPath);
                ResourceLocation trimResLoc = new ResourceLocation(trimPath); // minecraft namespace
                ResourceLocation trimNameResLoc = new ResourceLocation(MOD_ID, currentTrimName);

                // This is used for making the ExistingFileHelper acknowledge that this texture exist, so this will
                // avoid an IllegalArgumentException
                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

                // Trimmed armorItem files
                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc)
                        .texture("layer1", trimResLoc);

                // Non-trimmed armorItem file (normal variant)
                this.withExistingParent(itemRegistryObject.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                new ResourceLocation(MOD_ID,
                                        "item/" + itemRegistryObject.getId().getPath()));
            });
        }
    }
}
