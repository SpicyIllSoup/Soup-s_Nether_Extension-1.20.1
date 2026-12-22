package net.spicyillsoup.netherextension.data;

import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.item.NEItems;

import java.util.List;
import java.util.function.Consumer;

public class NERecipeProvider extends BlueprintRecipeProvider {

    public NERecipeProvider(PackOutput output) {
        super(NetherExtension.MOD_ID, output);
    }

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> c) {
        storageRecipes(c, RecipeCategory.MISC, NEItems.BLACK_ASH.get(), RecipeCategory.BUILDING_BLOCKS, NEBlocks.BLACK_ASH_BLOCK.get(),
                "black_ash_block", null, "black_ash_from_block", null);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, NEItems.SHROOMJUICE.get())
                .requires(NEItems.SHROOMFRUIT.get())
                .requires(NEItems.SHROOMFRUIT.get())
                .requires(NEItems.SHROOMFRUIT.get())
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_shroomfruit", has(NEItems.SHROOMFRUIT.get()))
                .save(c, id("shroomjuice"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, NEItems.TWISTED_SHROOMJUICE.get())
                .requires(NEItems.TWISTED_SHROOMFRUIT.get())
                .requires(NEItems.TWISTED_SHROOMFRUIT.get())
                .requires(NEItems.TWISTED_SHROOMFRUIT.get())
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_twisted_shroomfruit", has(NEItems.TWISTED_SHROOMFRUIT.get()))
                .save(c, id("twisted_shroomjuice"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, NEItems.ASHEN_ARROW.get())
                .pattern("###")
                .pattern("#f#")
                .pattern("###")
                .define('#', NEItems.BLACK_ASH.get())
                .define('f', Items.ARROW)
                .unlockedBy("has_black_ash", has(NEItems.BLACK_ASH.get()))
                .save(c, id("ashen_arrow"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS.get())
                .pattern("#b")
                .pattern("b#")
                .define('#', Items.NETHER_BRICK)
                .define('b', NEItems.BLACK_ASH.get())
                .unlockedBy("has_black_ash", has(NEItems.BLACK_ASH.get()))
                .save(c, id("ashen_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.ASHEN_NETHER_BRICKS.get())
                .unlockedBy("has_ashen_nether_bricks", has(NEBlocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.ASHEN_NETHER_BRICKS.get())
                .unlockedBy("has_ashen_nether_bricks", has(NEBlocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', NEBlocks.ASHEN_NETHER_BRICKS.get())
                .unlockedBy("has_ashen_nether_bricks", has(NEBlocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', NEBlocks.ASHEN_NETHER_BRICKS.get())
                .define('b', Items.NETHER_BRICK)
                .unlockedBy("has_ashen_nether_bricks", has(NEBlocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_FENCE_GATE.get())
                .pattern("#b#")
                .pattern("#b#")
                .define('b', NEBlocks.ASHEN_NETHER_BRICKS.get())
                .define('#', Items.NETHER_BRICK)
                .unlockedBy("has_ashen_nether_bricks", has(NEBlocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("ashen_nether_bricks_fence_gate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_ASHEN_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get())
                .unlockedBy("has_ashen_nether_bricks", has(NEBlocks.ASHEN_NETHER_BRICKS.get()))
                .save(c, id("chiseled_ashen_nether_bricks"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.NETHER_BRICKS_FENCE_GATE.get())
                .pattern("#b#")
                .pattern("#b#")
                .define('b', Blocks.NETHER_BRICKS)
                .define('#', Items.NETHER_BRICK)
                .unlockedBy("has_nether_bricks", has(Blocks.NETHER_BRICKS))
                .save(c, id("nether_bricks_fence_gate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS.get())
                .pattern("#b")
                .pattern("b#")
                .define('#', Items.NETHER_BRICK)
                .define('b', NEItems.WARPED_WART.get())
                .unlockedBy("has_warped_wart", has(NEItems.WARPED_WART.get()))
                .save(c, id("warped_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.WARPED_NETHER_BRICKS.get())
                .unlockedBy("has_warped_nether_bricks", has(NEBlocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.WARPED_NETHER_BRICKS.get())
                .unlockedBy("has_warped_nether_bricks", has(NEBlocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', NEBlocks.WARPED_NETHER_BRICKS.get())
                .unlockedBy("has_warped_nether_bricks", has(NEBlocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', NEBlocks.WARPED_NETHER_BRICKS.get())
                .define('b', Items.NETHER_BRICK)
                .unlockedBy("has_warped_nether_bricks", has(NEBlocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_FENCE_GATE.get())
                .pattern("#b#")
                .pattern("#b#")
                .define('b', NEBlocks.WARPED_NETHER_BRICKS.get())
                .define('#', Items.NETHER_BRICK)
                .unlockedBy("has_warped_nether_bricks", has(NEBlocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("warped_nether_bricks_fence_gate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_WARPED_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', NEBlocks.WARPED_NETHER_BRICKS_SLAB.get())
                .unlockedBy("has_warped_nether_bricks", has(NEBlocks.WARPED_NETHER_BRICKS.get()))
                .save(c, id("chiseled_warped_nether_bricks"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', Blocks.RED_NETHER_BRICK_SLAB)
                .unlockedBy("has_red_nether_bricks", has(Items.RED_NETHER_BRICKS))
                .save(c, id("chiseled_crimson_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CRIMSON_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', Items.RED_NETHER_BRICKS)
                .define('b', Items.NETHER_BRICK)
                .unlockedBy("has_red_nether_bricks", has(Items.RED_NETHER_BRICKS))
                .save(c, id("red_nether_bricks_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CRIMSON_NETHER_BRICKS_FENCE_GATE.get())
                .pattern("#b#")
                .pattern("#b#")
                .define('b', Blocks.RED_NETHER_BRICKS)
                .define('#', Items.NETHER_BRICK)
                .unlockedBy("has_red_nether_bricks", has(Blocks.RED_NETHER_BRICKS))
                .save(c, id("crimson_nether_bricks_fence_gate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS.get())
                .pattern("##")
                .pattern("##")
                .define('#', NEItems.LIVELY_NETHER_BRICK.get())
                .unlockedBy("has_lively_netherrack", has(NEBlocks.LIVELY_NETHERRACK.get()))
                .save(c, id("lively_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.LIVELY_NETHER_BRICKS.get())
                .unlockedBy("has_lively_nether_bricks", has(NEBlocks.LIVELY_NETHER_BRICKS.get()))
                .save(c, id("lively_nether_bricks_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.LIVELY_NETHER_BRICKS.get())
                .unlockedBy("has_lively_nether_bricks", has(NEBlocks.LIVELY_NETHER_BRICKS.get()))
                .save(c, id("lively_nether_bricks_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', NEBlocks.LIVELY_NETHER_BRICKS.get())
                .unlockedBy("has_lively_nether_bricks", has(NEBlocks.LIVELY_NETHER_BRICKS.get()))
                .save(c, id("lively_nether_bricks_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_FENCE.get(), 6)
                .pattern("#b#")
                .pattern("#b#")
                .define('#', NEBlocks.LIVELY_NETHER_BRICKS.get())
                .define('b', NEItems.LIVELY_NETHER_BRICK.get())
                .unlockedBy("has_lively_nether_bricks", has(NEBlocks.LIVELY_NETHER_BRICKS.get()))
                .save(c, id("lively_nether_bricks_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_LIVELY_NETHER_BRICKS.get())
                .pattern("#")
                .pattern("#")
                .define('#', NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get())
                .unlockedBy("has_lively_nether_bricks", has(NEBlocks.LIVELY_NETHER_BRICKS.get()))
                .save(c, id("chiseled_lively_nether_bricks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_FENCE_GATE.get())
                .pattern("#b#")
                .pattern("#b#")
                .define('b', NEBlocks.LIVELY_NETHER_BRICKS.get())
                .define('#', NEItems.LIVELY_NETHER_BRICK.get())
                .unlockedBy("has_lively_nether_bricks", has(NEBlocks.LIVELY_NETHER_BRICKS.get()))
                .save(c, id("lively_nether_bricks_fence_gate"));

        smeltingRecipe(c, List.of(NEBlocks.ASHEN_NETHER_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS,
                NEBlocks.CRACKED_ASHEN_NETHER_BRICKS.get(), 0.1F, 200, null);

        smeltingRecipe(c, List.of(Items.RED_NETHER_BRICKS), RecipeCategory.BUILDING_BLOCKS,
                NEBlocks.CRACKED_CRIMSON_NETHER_BRICKS.get(), 0.1F, 200, null);

        smeltingRecipe(c, List.of(NEBlocks.WARPED_NETHER_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS,
                NEBlocks.CRACKED_WARPED_NETHER_BRICKS.get(), 0.1F, 200, null);

        smeltingRecipe(c, List.of(NEBlocks.LIVELY_NETHER_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS,
                NEBlocks.CRACKED_LIVELY_NETHER_BRICKS.get(), 0.1F, 200, null);
        smeltingRecipe(c, List.of(NEBlocks.LIVELY_NETHERRACK.get()), RecipeCategory.MISC,
                NEItems.LIVELY_NETHER_BRICK.get(), 0.1F, 200, null);

        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_ASHEN_NETHER_BRICKS.get(), NEBlocks.ASHEN_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_STAIRS.get(), NEBlocks.ASHEN_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_SLAB.get(), NEBlocks.ASHEN_NETHER_BRICKS.get(), 2);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.ASHEN_NETHER_BRICKS_WALL.get(), NEBlocks.ASHEN_NETHER_BRICKS.get(), 1);

        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS.get(), Items.RED_NETHER_BRICKS, 1);

        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_WARPED_NETHER_BRICKS.get(), NEBlocks.WARPED_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_SLAB.get(), NEBlocks.WARPED_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_STAIRS.get(), NEBlocks.WARPED_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_NETHER_BRICKS_WALL.get(), NEBlocks.WARPED_NETHER_BRICKS.get(), 1);

        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_LIVELY_NETHER_BRICKS.get(), NEBlocks.LIVELY_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_SLAB.get(), NEBlocks.LIVELY_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_STAIRS.get(), NEBlocks.LIVELY_NETHER_BRICKS.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.LIVELY_NETHER_BRICKS_WALL.get(), NEBlocks.LIVELY_NETHER_BRICKS.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', Items.NETHERRACK)
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.POLISHED_NETHERRACK.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.POLISHED_NETHERRACK.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', NEBlocks.POLISHED_NETHERRACK.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("polished_netherrack_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_POLISHED_NETHERRACK.get())
                .pattern("#")
                .pattern("#")
                .define('#', NEBlocks.POLISHED_NETHERRACK_SLAB.get())
                .unlockedBy("has_netherrack", has(Items.NETHERRACK))
                .save(c, id("chiseled_polished_netherrack"));

        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK.get(), Items.NETHERRACK, 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_STAIRS.get(), Items.NETHERRACK, 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_SLAB.get(), Items.NETHERRACK, 2);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_WALL.get(), Items.NETHERRACK, 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_STAIRS.get(), NEBlocks.POLISHED_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_SLAB.get(), NEBlocks.POLISHED_NETHERRACK.get(), 2);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_NETHERRACK_WALL.get(), NEBlocks.POLISHED_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_POLISHED_NETHERRACK.get(), NEBlocks.POLISHED_NETHERRACK.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', NEBlocks.LIVELY_NETHERRACK.get())
                .unlockedBy("has_lively_netherrack", has(NEBlocks.LIVELY_NETHERRACK.get()))
                .save(c, id("polished_lively_netherrack"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.LIVELY_NETHERRACK.get())
                .unlockedBy("has_lively_netherrack", has(NEBlocks.LIVELY_NETHERRACK.get()))
                .save(c, id("polished_lively_netherrack_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.LIVELY_NETHERRACK.get())
                .unlockedBy("has_lively_netherrack", has(NEBlocks.LIVELY_NETHERRACK.get()))
                .save(c, id("polished_lively_netherrack_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .define('#', NEBlocks.LIVELY_NETHERRACK.get())
                .unlockedBy("has_lively_netherrack", has(NEBlocks.LIVELY_NETHERRACK.get()))
                .save(c, id("polished_lively_netherrack_wall"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK.get())
                .pattern("#")
                .pattern("#")
                .define('#', NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get())
                .unlockedBy("has_lively_netherrack", has(NEBlocks.LIVELY_NETHERRACK.get()))
                .save(c, id("chiseled_lively_netherrack"));
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK.get(), NEBlocks.LIVELY_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(), NEBlocks.LIVELY_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(), NEBlocks.LIVELY_NETHERRACK.get(), 2);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(), NEBlocks.LIVELY_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_STAIRS.get(), NEBlocks.POLISHED_LIVELY_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_SLAB.get(), NEBlocks.POLISHED_LIVELY_NETHERRACK.get(), 2);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_LIVELY_NETHERRACK_WALL.get(), NEBlocks.POLISHED_LIVELY_NETHERRACK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_POLISHED_LIVELY_NETHERRACK.get(), NEBlocks.POLISHED_LIVELY_NETHERRACK.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_GLOWSTONE.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', Items.GLOWSTONE)
                .unlockedBy("has_glowstone", has(Items.GLOWSTONE))
                .save(c, id("polished_glowstone"));
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_GLOWSTONE.get(), Items.GLOWSTONE, 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.POLISHED_GLOWSTONE.get(), Items.GLOWSTONE, 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_POLISHED_GLOWSTONE.get(), NEBlocks.POLISHED_GLOWSTONE.get(), 1);

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(NEBlocks.RAW_IGNITE.get()), RecipeCategory.MISC,
                        NEItems.IGNITE_INGOT.get(), 0.7F, 100)
                .group("ignite_ingot")
                .unlockedBy("has_raw_ignite", has(NEBlocks.RAW_IGNITE.get()))
                .save(c, id("ignite_ingot_from_blasting_raw_ignite"));
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(NEBlocks.BOOMSTONE.get()), RecipeCategory.MISC,
                        NEBlocks.RAW_IGNITE.get(), 0.7F, 100)
                .group("raw_ignite")
                .unlockedBy("has_boomstone", has(NEBlocks.BOOMSTONE.get()))
                .save(c, id("raw_ignite_from_blasting_boomstone"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.IGNITE_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', NEItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(NEItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, NEItems.IGNITE_INGOT.get(), 9)
                .requires(NEBlocks.IGNITE_BLOCK.get())
                .unlockedBy("has_ignite_block", has(NEBlocks.IGNITE_BLOCK.get()))
                .save(c, id("ignite_ingot_from_block"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, NEItems.IGNITE_INGOT.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', NEItems.IGNITE_NUGGET.get())
                .unlockedBy("has_ignite_nugget", has(NEItems.IGNITE_NUGGET.get()))
                .save(c, id("ignite_ingot_from_nuggets"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, NEItems.IGNITE_NUGGET.get(), 9)
                .requires(NEItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(NEItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_nugget_from_ingot"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.IGNITE_TILES.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', NEBlocks.IGNITE_BLOCK.get())
                .unlockedBy("has_ignite_block", has(NEBlocks.IGNITE_BLOCK.get()))
                .save(c, id("ignite_tiles"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, NEBlocks.IGNITE_BARS.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', NEItems.IGNITE_INGOT.get())
                .unlockedBy("has_ignite_ingot", has(NEItems.IGNITE_INGOT.get()))
                .save(c, id("ignite_bars"));
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.IGNITE_TILES.get(), NEBlocks.IGNITE_BLOCK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_IGNITE_TILES.get(), NEBlocks.IGNITE_BLOCK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHISELED_IGNITE_TILES.get(), NEBlocks.IGNITE_TILES.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.IGNITE_PILLAR.get(), NEBlocks.IGNITE_BLOCK.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.HEATED_IGNITE_TILES.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', NEBlocks.HEATED_IGNITE_BLOCK.get())
                .unlockedBy("has_heated_ignite_block", has(NEBlocks.HEATED_IGNITE_BLOCK.get()))
                .save(c, id("heated_ignite_tiles"));
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.HEATED_IGNITE_TILES.get(), NEBlocks.HEATED_IGNITE_BLOCK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.HEATED_CHISELED_IGNITE_TILES.get(), NEBlocks.HEATED_IGNITE_BLOCK.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.HEATED_CHISELED_IGNITE_TILES.get(), NEBlocks.HEATED_IGNITE_TILES.get(), 1);
        stonecutterRecipe(c, RecipeCategory.BUILDING_BLOCKS, NEBlocks.HEATED_IGNITE_PILLAR.get(), NEBlocks.HEATED_IGNITE_BLOCK.get(), 1);

        foodCookingRecipes(c, NEItems.RIBS.get(), NEItems.COOKED_RIBS.get());

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ItemTags.PLANKS), RecipeCategory.BUILDING_BLOCKS,
                        NEBlocks.CHARRED_PLANKS.get(), 0.35F, 200)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(c, id("charred_planks"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, NEBlocks.CHARRED_DOOR.get(), 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_door"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, NEBlocks.CHARRED_TRAPDOOR.get(), 2)
                .pattern("###")
                .pattern("###")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_trapdoor"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, NEBlocks.CHARRED_SIGN.getFirst().get(), 3)
                .pattern("###")
                .pattern("###")
                .pattern(" X ")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .define('X', Items.STICK)
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_sign"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHARRED_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHARRED_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHARRED_FENCE.get(), 3)
                .pattern("#r#")
                .pattern("#r#")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .define('r', Items.STICK)
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CHARRED_FENCE_GATE.get())
                .pattern("#r#")
                .pattern("#r#")
                .define('r', NEBlocks.CHARRED_PLANKS.get())
                .define('#', Items.STICK)
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_fence_gate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, NEBlocks.CHARRED_PRESSURE_PLATE.get())
                .pattern("##")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_pressure_plate"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, NEBlocks.CHARRED_BUTTON.get())
                .requires(NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("has_charred_planks", has(NEBlocks.CHARRED_PLANKS.get()))
                .save(c, id("charred_button"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TRANSPORTATION, NEItems.CHARRED_BOAT.get())
                .pattern("# #")
                .pattern("###")
                .define('#', NEBlocks.CHARRED_PLANKS.get())
                .unlockedBy("in_water", insideOf(Blocks.WATER))
                .save(c, id("charred_boat"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.TRANSPORTATION, NEItems.CHARRED_CHEST_BOAT.get())
                .requires(Items.CHEST).requires(NEItems.CHARRED_BOAT.get())
                .unlockedBy("has_boat", has(NEItems.CHARRED_BOAT.get()))
                .save(c, id("charred_chest_boat"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CRIMSON_ROOT_THATCH.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', Items.CRIMSON_ROOTS)
                .unlockedBy("has_crimson_roots", has(Items.CRIMSON_ROOTS))
                .save(c, id("crimson_root_thatch"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CRIMSON_ROOT_THATCH_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.CRIMSON_ROOT_THATCH.get())
                .unlockedBy("has_crimson_roots", has(Items.CRIMSON_ROOTS))
                .save(c, id("crimson_root_thatch_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.CRIMSON_ROOT_THATCH_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.CRIMSON_ROOT_THATCH.get())
                .unlockedBy("has_crimson_roots", has(Items.CRIMSON_ROOTS))
                .save(c, id("crimson_root_thatch_slab"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.WARPED_WART_BLOCK)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', NEItems.WARPED_WART.get())
                .unlockedBy("has_warped_wart", has(NEItems.WARPED_WART.get()))
                .save(c, id("warped_wart_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_ROOT_THATCH.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', Items.WARPED_ROOTS)
                .unlockedBy("has_warped_roots", has(Items.WARPED_ROOTS))
                .save(c, id("warped_root_thatch"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_ROOT_THATCH_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', NEBlocks.WARPED_ROOT_THATCH.get())
                .unlockedBy("has_warped_roots", has(Items.WARPED_ROOTS))
                .save(c, id("warped_root_thatch_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, NEBlocks.WARPED_ROOT_THATCH_SLAB.get(), 6)
                .pattern("###")
                .define('#', NEBlocks.WARPED_ROOT_THATCH.get())
                .unlockedBy("has_warped_roots", has(Items.WARPED_ROOTS))
                .save(c, id("warped_root_thatch_slab"));

        lamp(c, Items.SHROOMLIGHT, NEBlocks.SHROOMLAMP.get(), "shroomlamp");
        lamp(c, NEBlocks.TWISTED_SHROOMLIGHT.get(), NEBlocks.TWISTED_SHROOMLAMP.get(), "twisted_shroomlamp");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL, 3)
                .requires(NEItems.HOGLIN_TUSK.get())
                .unlockedBy("has_hoglin_tusk", has(NEItems.HOGLIN_TUSK.get()))
                .save(c, id("bone_meal_from_tusk"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, NEItems.WITHER_BONE_MEAL.get(), 3)
                .requires(NEItems.WITHER_BONE.get())
                .unlockedBy("has_wither_bone", has(NEItems.WITHER_BONE.get()))
                .save(c, id("wither_bone_meal"));
        storageRecipes(c, RecipeCategory.MISC, NEItems.WITHER_BONE_MEAL.get(), RecipeCategory.BUILDING_BLOCKS, NEBlocks.WITHER_BONE_BLOCK.get(),
                "wither_bone_block", null, "wither_bone_meal_from_block", null);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, NEItems.GALLOPEDE_SHELL_HELMET.get())
                .pattern("###")
                .pattern("# #")
                .define('#', NEItems.GALLOPEDE_SHELL.get())
                .unlockedBy("has_gallopede_shell", has(NEItems.GALLOPEDE_SHELL.get()))
                .save(c, id("gallopede_shell_helmet"));

        storageRecipes(c, RecipeCategory.FOOD, NEItems.SHROOMFRUIT.get(), RecipeCategory.DECORATIONS, NEBlocks.SHROOMFRUIT_CRATE.get(),
                "shroomfruit_crate", null, "shroomfruit_from_crate", null);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, NEItems.WARPED_WART.get(), 9)
                .requires(NEBlocks.WARPED_WART_SACK.get())
                .unlockedBy("has_warped_wart_sack_block", has(NEBlocks.WARPED_WART_SACK.get()))
                .save(c, id("warped_wart_from_sack"));

        storageRecipes(c, RecipeCategory.FOOD, NEItems.TWISTED_SHROOMFRUIT.get(), RecipeCategory.DECORATIONS, NEBlocks.TWISTED_SHROOMFRUIT_CRATE.get(),
                "twisted_shroomfruit_crate", null, "twisted_shroomfruit_from_crate", null);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, NEBlocks.WORLD_CHEST.get())
                .pattern("###")
                .pattern("#e#")
                .pattern("###")
                .define('#', Items.CRYING_OBSIDIAN)
                .define('e', Items.ENDER_EYE)
                .unlockedBy("has_ender_eye", has(Items.ENDER_EYE))
                .save(c, id("world_chest"));
    }

    private void lamp(Consumer<FinishedRecipe> c, ItemLike light, ItemLike lamp, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, lamp)
                .pattern(" # ")
                .pattern("#b#")
                .pattern(" # ")
                .define('#', Items.REDSTONE)
                .define('b', light)
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(c, id(name));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(NetherExtension.MOD_ID, path);
    }
}
