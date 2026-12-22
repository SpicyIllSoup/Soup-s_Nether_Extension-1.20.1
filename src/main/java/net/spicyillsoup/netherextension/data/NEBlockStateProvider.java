package net.spicyillsoup.netherextension.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.block.custom.HangingWartBlock;

import java.util.List;

public class NEBlockStateProvider extends BlueprintBlockStateProvider {

    public NEBlockStateProvider(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (RegistryObject<Block> block : List.of(
                NEBlocks.BLACK_ASH_BLOCK,
                NEBlocks.ASHEN_NETHER_BRICKS,
                NEBlocks.CHISELED_ASHEN_NETHER_BRICKS,
                NEBlocks.CRACKED_ASHEN_NETHER_BRICKS,
                NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS,
                NEBlocks.CRACKED_CRIMSON_NETHER_BRICKS,
                NEBlocks.WARPED_NETHER_BRICKS,
                NEBlocks.CHISELED_WARPED_NETHER_BRICKS,
                NEBlocks.CRACKED_WARPED_NETHER_BRICKS,
                NEBlocks.BOOMSTONE,
                NEBlocks.POLISHED_NETHERRACK,
                NEBlocks.CHISELED_POLISHED_NETHERRACK,
                NEBlocks.CHISELED_GLOWSTONE,
                NEBlocks.POLISHED_GLOWSTONE,
                NEBlocks.CHISELED_POLISHED_GLOWSTONE,
                NEBlocks.UMBRAL_WART_BLOCK,
                NEBlocks.TWISTED_SHROOMLIGHT,
                NEBlocks.HOLLOW_TWISTED_SHROOMLIGHT,
                NEBlocks.HOLLOW_SHROOMLIGHT,
                NEBlocks.IGNITE_ORE,
                NEBlocks.RAW_IGNITE,
                NEBlocks.IGNITE_BLOCK,
                NEBlocks.IGNITE_TILES,
                NEBlocks.CHISELED_IGNITE_TILES,
                NEBlocks.HEATED_RAW_IGNITE,
                NEBlocks.HEATED_IGNITE_BLOCK,
                NEBlocks.HEATED_IGNITE_TILES,
                NEBlocks.HEATED_CHISELED_IGNITE_TILES,
                NEBlocks.GLOWING_OBSIDIAN,
                NEBlocks.CHARRED_PLANKS,
                NEBlocks.COBALT_OBSIDIAN,
                NEBlocks.COBALT_WART,
                NEBlocks.GLISTERING_WART,
                NEBlocks.PYRITE_ORE,
                NEBlocks.PYRITE_SLABS,
                NEBlocks.PYRITE_BLOCK,
                NEBlocks.PYRITE_BRICKS,
                NEBlocks.PYRITE_LANTERN,
                NEBlocks.PYRITE_ROOFING,
                NEBlocks.PYRITE_TILES,
                NEBlocks.CARVED_PYRITE,
                NEBlocks.NETHER_RUBY_ORE,
                NEBlocks.NETHER_RUBY_BLOCK,
                NEBlocks.LIVELY_GOLD_ORE,
                NEBlocks.LIVELY_QUARTZ_ORE,
                NEBlocks.LIVELY_NETHERRACK,
                NEBlocks.POLISHED_LIVELY_NETHERRACK,
                NEBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK,
                NEBlocks.LIVELY_NETHER_BRICKS,
                NEBlocks.CRACKED_LIVELY_NETHER_BRICKS,
                NEBlocks.CHISELED_LIVELY_NETHER_BRICKS
        )) {
            simpleBlockWithItem(block.get(), cubeAll(block.get()));
        }

        ModelFile variante1 = models().cubeAll("flesh", modLoc("block/flesh"));
        ModelFile variante2 = models().cubeAll("flesh_alt", modLoc("block/flesh_alt"));
        getVariantBuilder(NEBlocks.FLESH.get())
                .partialState()
                .modelForState()
                .modelFile(variante1).weight(35).nextModel()
                .modelFile(variante2).weight(65).addModel();
        simpleBlockItem(NEBlocks.FLESH.get(), variante1);

        // Carteles (Blueprint): modelo de partículas + blockstate de pie y de pared + modelo de item plano
        signBlocks(NEBlocks.CHARRED_PLANKS, NEBlocks.CHARRED_SIGN);
        // Cartel colgante: las partículas salen del tronco descortezado
        //hangingSignBlocks(NEBlocks.CHARRED_STRIPPED_CHERRY_LOG, NEBlocks.CHARRED_HANGING_SIGN);

        bars(NEBlocks.IGNITE_BARS);
        bars(NEBlocks.HEATED_IGNITE_BARS);

        fenceGate(NEBlocks.ASHEN_NETHER_BRICKS_FENCE_GATE, blockTexture(NEBlocks.ASHEN_NETHER_BRICKS.get()));
        fenceGate(NEBlocks.NETHER_BRICKS_FENCE_GATE, blockTexture(Blocks.NETHER_BRICKS));
        fenceGate(NEBlocks.CRIMSON_NETHER_BRICKS_FENCE_GATE, blockTexture(Blocks.RED_NETHER_BRICKS));
        fenceGate(NEBlocks.WARPED_NETHER_BRICKS_FENCE_GATE, blockTexture(NEBlocks.WARPED_NETHER_BRICKS.get()));
        fenceGate(NEBlocks.LIVELY_NETHER_BRICKS_FENCE_GATE, blockTexture(NEBlocks.LIVELY_NETHER_BRICKS.get()));

        stairs(NEBlocks.PYRITE_STAIRS, blockTexture(NEBlocks.PYRITE_BLOCK.get()));
        slab(NEBlocks.PYRITE_SLAB, NEBlocks.PYRITE_SLABS, blockTexture(NEBlocks.PYRITE_BLOCK.get()));

        stairs(NEBlocks.PYRITE_ROOFING_STAIRS, blockTexture(NEBlocks.PYRITE_ROOFING.get()));
        slab(NEBlocks.PYRITE_ROOFING_SLAB, NEBlocks.PYRITE_ROOFING, blockTexture(NEBlocks.PYRITE_ROOFING.get()));

        stairs(NEBlocks.ASHEN_NETHER_BRICKS_STAIRS, blockTexture(NEBlocks.ASHEN_NETHER_BRICKS.get()));
        slab(NEBlocks.ASHEN_NETHER_BRICKS_SLAB, NEBlocks.ASHEN_NETHER_BRICKS, blockTexture(NEBlocks.ASHEN_NETHER_BRICKS.get()));
        wall(NEBlocks.ASHEN_NETHER_BRICKS_WALL, blockTexture(NEBlocks.ASHEN_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) NEBlocks.ASHEN_NETHER_BRICKS_FENCE.get()), blockTexture(NEBlocks.ASHEN_NETHER_BRICKS.get()));

        stairs(NEBlocks.LIVELY_NETHER_BRICKS_STAIRS, blockTexture(NEBlocks.LIVELY_NETHER_BRICKS.get()));
        slab(NEBlocks.LIVELY_NETHER_BRICKS_SLAB, NEBlocks.LIVELY_NETHER_BRICKS, blockTexture(NEBlocks.LIVELY_NETHER_BRICKS.get()));
        wall(NEBlocks.LIVELY_NETHER_BRICKS_WALL, blockTexture(NEBlocks.LIVELY_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) NEBlocks.LIVELY_NETHER_BRICKS_FENCE.get()), blockTexture(NEBlocks.LIVELY_NETHER_BRICKS.get()));

        fence(NEBlocks.CRIMSON_NETHER_BRICKS_FENCE, blockTexture(Blocks.RED_NETHER_BRICKS));

        stairs(NEBlocks.WARPED_NETHER_BRICKS_STAIRS, blockTexture(NEBlocks.WARPED_NETHER_BRICKS.get()));
        slab(NEBlocks.WARPED_NETHER_BRICKS_SLAB, NEBlocks.WARPED_NETHER_BRICKS, blockTexture(NEBlocks.WARPED_NETHER_BRICKS.get()));
        wall(NEBlocks.WARPED_NETHER_BRICKS_WALL, blockTexture(NEBlocks.WARPED_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) NEBlocks.WARPED_NETHER_BRICKS_FENCE.get()), blockTexture(NEBlocks.WARPED_NETHER_BRICKS.get()));

        stairs(NEBlocks.POLISHED_NETHERRACK_STAIRS, blockTexture(NEBlocks.POLISHED_NETHERRACK.get()));
        slab(NEBlocks.POLISHED_NETHERRACK_SLAB, NEBlocks.POLISHED_NETHERRACK, blockTexture(NEBlocks.POLISHED_NETHERRACK.get()));
        wall(NEBlocks.POLISHED_NETHERRACK_WALL, blockTexture(NEBlocks.POLISHED_NETHERRACK.get()));

        stairs(NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS, blockTexture(NEBlocks.POLISHED_LIVELY_NETHERRACK.get()));
        slab(NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB, NEBlocks.POLISHED_LIVELY_NETHERRACK, blockTexture(NEBlocks.POLISHED_LIVELY_NETHERRACK.get()));
        wall(NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL, blockTexture(NEBlocks.POLISHED_LIVELY_NETHERRACK.get()));

        stairs(NEBlocks.CHARRED_STAIRS, blockTexture(NEBlocks.CHARRED_PLANKS.get()));
        slab(NEBlocks.CHARRED_SLAB, NEBlocks.CHARRED_PLANKS, blockTexture(NEBlocks.CHARRED_PLANKS.get()));
        fenceBlock(((FenceBlock) NEBlocks.CHARRED_FENCE.get()), blockTexture(NEBlocks.CHARRED_PLANKS.get()));
        fenceGate(NEBlocks.CHARRED_FENCE_GATE, blockTexture(NEBlocks.CHARRED_PLANKS.get()));
        buttonBlock(((ButtonBlock) NEBlocks.CHARRED_BUTTON.get()), blockTexture(NEBlocks.CHARRED_PLANKS.get()));
        pressurePlate(NEBlocks.CHARRED_PRESSURE_PLATE, blockTexture(NEBlocks.CHARRED_PLANKS.get()));

        doorBlockWithRenderType((DoorBlock) NEBlocks.CHARRED_DOOR.get(),
                modLoc("block/charred_door_bottom"), modLoc("block/charred_door_top"), mcLoc("cutout"));
        trapdoorBlockWithRenderType((TrapDoorBlock) NEBlocks.CHARRED_TRAPDOOR.get(),
                modLoc("block/charred_trapdoor"), true, mcLoc("cutout"));
        simpleBlockItem(NEBlocks.CHARRED_TRAPDOOR.get(), unchecked(modLoc("block/charred_trapdoor_bottom")));

        fumarole(NEBlocks.NETHERRACK_FUMAROLE,
                mcLoc("block/netherrack"),
                mcLoc("block/netherrack"),
                modLoc("block/netherrack_fumarole"));
        fumarole(NEBlocks.BLACKSTONE_FUMAROLE,
                mcLoc("block/blackstone"),
                mcLoc("block/blackstone"),
                modLoc("block/blackstone_fumarole"));
        fumarole(NEBlocks.BASALT_FUMAROLE,
                mcLoc("block/basalt_side"),
                mcLoc("block/basalt_top"),
                modLoc("block/basalt_fumarole"));

        simpleBlockWithItem(NEBlocks.IGNITE_PILLAR.get(),
                models().cubeColumn("ignite_pillar", modLoc("block/ignite_pillar"), modLoc("block/ignite_pillar_top")));
        simpleBlockWithItem(NEBlocks.HEATED_IGNITE_PILLAR.get(),
                models().cubeColumn("heated_ignite_pillar", modLoc("block/heated_ignite_pillar"), modLoc("block/heated_ignite_pillar_top")));
        simpleBlockWithItem(NEBlocks.PYRITE_BRICK_PILLAR.get(),
                models().cubeColumn("pyrite_brick_pillar", modLoc("block/pyrite_brick_pillar_side"), modLoc("block/pyrite_brick_pillar_top")));

        simpleBlockWithItem(NEBlocks.CHISELED_PYRITE.get(),
                models().cubeColumn("chiseled_pyrite", modLoc("block/chiseled_pyrite"), modLoc("block/chiseled_pyrite_top")));

        simpleBlockWithItem(NEBlocks.UMBRAL_NYLIUM.get(),
                models().cubeBottomTop("umbral_nylium",
                        modLoc("block/umbral_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/umbral_nylium")));
        simpleBlockWithItem(NEBlocks.COBALT_NYLIUM.get(),
                models().cubeBottomTop("cobalt_nylium",
                        modLoc("block/cobalt_nylium_side"),
                        mcLoc("block/blackstone"),
                        modLoc("block/cobalt_nylium")));
        simpleBlockWithItem(NEBlocks.GLISTERING_NYLIUM.get(),
                models().cubeBottomTop("glistering_nylium",
                        modLoc("block/glistering_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/glistering_wart")));
        simpleBlockWithItem(NEBlocks.VERDANT_NYLIUM.get(),
                models().cubeBottomTop("verdant_nylium",
                        modLoc("block/verdant_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/verdant_nylium")));
        simpleBlockWithItem(NEBlocks.WITHERED_NYLIUM.get(),
                models().cubeBottomTop("withered_nylium",
                        modLoc("block/withered_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/withered_nylium")));
        simpleBlockWithItem(NEBlocks.ELDER_NYLIUM.get(),
                models().cubeBottomTop("elder_nylium",
                        modLoc("block/elder_nylium_side"),
                        modLoc("block/lively_netherrack"),
                        modLoc("block/elder_nylium")));

        RotatedPillarBlock bone = (RotatedPillarBlock) NEBlocks.WITHER_BONE_BLOCK.get();
        axisBlock(bone, modLoc("block/wither_bone_block_side"), modLoc("block/wither_bone_block_top"));
        simpleBlockItem(bone, unchecked(modLoc("block/wither_bone_block")));

        lamp(NEBlocks.SHROOMLAMP, "shroomlamp");
        lamp(NEBlocks.TWISTED_SHROOMLAMP, "twisted_shroomlamp");

        nyliumPath(NEBlocks.CRIMSON_NYLIUM_PATH, "crimson_nylium_path");
        nyliumPath(NEBlocks.WARPED_NYLIUM_PATH, "warped_nylium_path");

        thatch(NEBlocks.CRIMSON_ROOT_THATCH, NEBlocks.CRIMSON_ROOT_THATCH_STAIRS,
                NEBlocks.CRIMSON_ROOT_THATCH_SLAB, "crimson_root_thatch");
        thatch(NEBlocks.WARPED_ROOT_THATCH, NEBlocks.WARPED_ROOT_THATCH_STAIRS,
                NEBlocks.WARPED_ROOT_THATCH_SLAB, "warped_root_thatch");

        crate(NEBlocks.SHROOMFRUIT_CRATE, "shroomfruit_crate");
        crate(NEBlocks.TWISTED_SHROOMFRUIT_CRATE, "twisted_shroomfruit_crate");
        crate(NEBlocks.WARPED_WART_SACK, "warped_wart_sack");

        shroomstem(NEBlocks.SHROOMSTEM);
        shroomstem(NEBlocks.TWISTED_SHROOMSTEM);

        simpleBlock(NEBlocks.WORLD_CHEST.get(),
                models().getBuilder("world_chest")
                        .parent(unchecked(mcLoc("block/block")))
                        .texture("particle", mcLoc("block/obsidian")));

        hangingWart(NEBlocks.WARPED_WART);
    }
    private void stairs(RegistryObject<Block> block, ResourceLocation texture) {
        stairsBlock((StairBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void slab(RegistryObject<Block> slab, RegistryObject<Block> fullBlock, ResourceLocation texture) {
        slabBlock((SlabBlock) slab.get(), modLoc("block/" + fullBlock.getId().getPath()), texture);
        simpleBlockItem(slab.get(), unchecked(modLoc("block/" + slab.getId().getPath())));
    }

    private void wall(RegistryObject<Block> block, ResourceLocation texture) {
        wallBlock((WallBlock) block.get(), texture);
        simpleBlockItem(block.get(), models().wallInventory(block.getId().getPath() + "_inventory", texture));
    }

    private void fence(RegistryObject<Block> block, ResourceLocation texture) {
        fenceBlock((FenceBlock) block.get(), texture);
        simpleBlockItem(block.get(), models().fenceInventory(block.getId().getPath() + "_inventory", texture));
    }

    private void fenceGate(RegistryObject<Block> block, ResourceLocation texture) {
        fenceGateBlock((FenceGateBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void pressurePlate(RegistryObject<Block> block, ResourceLocation texture) {
        pressurePlateBlock((PressurePlateBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void lamp(RegistryObject<Block> block, String name) {
        ModelFile off = models().cubeAll(name, modLoc("block/" + name));
        ModelFile on = models().cubeAll(name + "_on", modLoc("block/" + name + "_on"));

        getVariantBuilder(block.get())
                .partialState().with(RedstoneLampBlock.LIT, false).modelForState().modelFile(off).addModel()
                .partialState().with(RedstoneLampBlock.LIT, true).modelForState().modelFile(on).addModel();
        simpleBlockItem(block.get(), off);
    }

    private void bars(RegistryObject<Block> block) {
        String name = block.getId().getPath();
        ResourceLocation pane = modLoc("block/" + name);
        ResourceLocation edge = modLoc("block/" + name + "_edge");
        paneBlockWithRenderType((IronBarsBlock) block.get(), pane, edge, "cutout_mipped");
        itemModels().withExistingParent(name, mcLoc("item/generated")).texture("layer0", pane);
    }

    private void nyliumPath(RegistryObject<Block> block, String name) {
        BlockModelBuilder model = models().getBuilder(name)
                .parent(unchecked(mcLoc("block/block")))
                .texture("particle", mcLoc("block/netherrack"))
                .texture("top", modLoc("block/" + name + "_top"))
                .texture("side", modLoc("block/" + name + "_side"))
                .texture("bottom", mcLoc("block/netherrack"));

        var element = model.element().from(0, 0, 0).to(16, 15, 16);
        element.face(Direction.DOWN).uvs(0, 0, 16, 16).texture("#bottom").cullface(Direction.DOWN).end();
        element.face(Direction.UP).uvs(0, 0, 16, 16).texture("#top").end();
        for (Direction side : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
            element.face(side).uvs(0, 1, 16, 16).texture("#side").cullface(side).end();
        }
        element.end();

        simpleBlockWithItem(block.get(), model);
    }

    private void crate(RegistryObject<Block> block, String name) {
        BlockModelBuilder model = models().getBuilder(name)
                .parent(unchecked(mcLoc("block/cube_bottom_top")))
                .texture("top", modLoc("block/" + name + "_top"))
                .texture("bottom", modLoc("block/" + name + "_bottom"))
                .texture("side", modLoc("block/" + name + "_side"));

        simpleBlockWithItem(block.get(), model);
    }

    private void thatch(RegistryObject<Block> block, RegistryObject<Block> stairs,
                        RegistryObject<Block> slab, String name) {
        ModelFile full = thatchModel(name, "template_thatch", name);
        simpleBlockWithItem(block.get(), full);

        thatchStairs((StairBlock) stairs.get(), name);

        ModelFile bottom = thatchModel(name + "_slab", "template_thatch_slab", name);
        ModelFile top = thatchModel(name + "_slab_top", "template_thatch_slab_top", name);
        slabBlock((SlabBlock) slab.get(), bottom, top, full);
        simpleBlockItem(slab.get(), bottom);
    }

    private static final int STRAIGHT_TOP_YAW = 180;
    private static final int CORNER_TOP_YAW = 0;

    private void thatchStairs(StairBlock block, String name) {
        ModelFile straight    = thatchModel(name + "_stairs",           "template_thatch_stairs",           name);
        ModelFile inner       = thatchModel(name + "_stairs_inner",     "template_thatch_stairs_inner",     name);
        ModelFile outer       = thatchModel(name + "_stairs_outer",     "template_thatch_stairs_outer",     name);
        ModelFile straightTop = thatchModel(name + "_stairs_top",       "template_thatch_stairs_top",       name);
        ModelFile innerTop    = thatchModel(name + "_stairs_inner_top", "template_thatch_stairs_inner_top", name);
        ModelFile outerTop    = thatchModel(name + "_stairs_outer_top", "template_thatch_stairs_outer_top", name);

        getVariantBuilder(block).forAllStatesExcept(state -> {
            Direction facing = state.getValue(StairBlock.FACING);
            boolean top = state.getValue(StairBlock.HALF) == Half.TOP;
            StairsShape shape = state.getValue(StairBlock.SHAPE);

            int yRot = (int) facing.getClockWise().toYRot();
            if (shape == StairsShape.INNER_LEFT || shape == StairsShape.OUTER_LEFT) yRot += 270;
            if (top) yRot += (shape == StairsShape.STRAIGHT ? STRAIGHT_TOP_YAW : CORNER_TOP_YAW);
            yRot %= 360;

            ModelFile model = switch (shape) {
                case STRAIGHT -> top ? straightTop : straight;
                case INNER_LEFT, INNER_RIGHT -> top ? innerTop : inner;
                default -> top ? outerTop : outer;
            };

            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationY(yRot)
                    .uvLock(yRot != 0)
                    .build();
        }, StairBlock.WATERLOGGED);

        simpleBlockItem(block, straight);
    }

    private BlockModelBuilder thatchModel(String modelName, String template, String textureName) {
        BlockModelBuilder model = models().getBuilder(modelName)
                .parent(unchecked(new ResourceLocation("blueprint", "block/" + template)))
                .texture("thatch", modLoc("block/" + textureName))
                .texture("extrudes", modLoc("block/" + textureName + "_extrudes"));
        model.renderType("minecraft:cutout_mipped");
        return model;
    }

    private void fumarole(RegistryObject<Block> slab,
            ResourceLocation bottomTexture,
            ResourceLocation topTexture,
            ResourceLocation sideTexture) {

        ModelFile model = models().slab(slab.getId().getPath(),
                bottomTexture,
                topTexture,
                sideTexture);

        getVariantBuilder(slab.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());

        simpleBlockItem(slab.get(), unchecked(modLoc("block/" + slab.getId().getPath())));
    }

    private void shroomstem(RegistryObject<Block> block) {
        String name = block.getId().getPath();
        BlockModelBuilder model = models().cross(name, modLoc("block/" + name));
        model.renderType("minecraft:cutout");
        simpleBlock(block.get(), model);
        itemModels().withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("block/" + name));
    }

    private void hangingWart(RegistryObject<Block> block) {
        ModelFile[] stages = new ModelFile[3];
        for (int i = 0; i < 3; i++) {
            stages[i] = hangingCrop("warped_wart_stage" + i, modLoc("block/warped_wart_stage" + i));
        }
        getVariantBuilder(block.get()).forAllStates(state -> {
            int age = state.getValue(HangingWartBlock.AGE);
            return ConfiguredModel.builder().modelFile(stages[age == 0 ? 0 : age == 3 ? 2 : 1]).build();
        });
    }

    private BlockModelBuilder hangingCrop(String name, ResourceLocation texture) {
        BlockModelBuilder model = models().getBuilder(name)
                .texture("crop", texture)
                .texture("particle", "#crop");
        model.ao(false);
        model.renderType("minecraft:cutout");

        for (int x : new int[]{4, 12}) {
            var plane = model.element().from(x, 1, 0).to(x, 16, 16);
            plane.face(Direction.EAST).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.face(Direction.WEST).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.end();
        }

        for (int z : new int[]{4, 12}) {
            var plane = model.element().from(0, 1, z).to(16, 16, z);
            plane.face(Direction.NORTH).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.face(Direction.SOUTH).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.end();
        }
        return model;
    }

    private static ModelFile unchecked(ResourceLocation location) {
        return new ModelFile.UncheckedModelFile(location);
    }
}
