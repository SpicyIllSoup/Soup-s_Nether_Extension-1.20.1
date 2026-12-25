package net.spicyillsoup.netherextension.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraft.data.tags.ItemTagsProvider;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.NETags;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.item.NEItems;
import javax.annotation.Nullable;

import java.util.concurrent.CompletableFuture;

public class NEItemTagsProvider extends ItemTagsProvider {

    public NEItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                              CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
                              @Nullable ExistingFileHelper helper) {
        super(output, lookup, blockTags, NetherExtension.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.ARROWS).add(NEItems.ASHEN_ARROW.get());

        tag(NETags.SHROOMJUICE).add(NEItems.SHROOMJUICE.get());

        tag(ItemTags.TRIMMABLE_ARMOR).add(NEItems.GALLOPEDE_SHELL_HELMET.get());

        tag(ItemTags.BOATS).add(NEItems.CHARRED_BOAT.get());

        tag(ItemTags.CHEST_BOATS).add(NEItems.CHARRED_CHEST_BOAT.get());

        tag(ItemTags.PLANKS).add(NEBlocks.CHARRED_PLANKS.get().asItem());
        tag(ItemTags.WOODEN_STAIRS).add(NEBlocks.CHARRED_STAIRS.get().asItem());
        tag(ItemTags.WOODEN_SLABS).add(NEBlocks.CHARRED_SLAB.get().asItem());
        tag(ItemTags.WOODEN_FENCES).add(NEBlocks.CHARRED_FENCE.get().asItem());
        tag(ItemTags.WOODEN_BUTTONS).add(NEBlocks.CHARRED_BUTTON.get().asItem());
        tag(ItemTags.WOODEN_PRESSURE_PLATES).add(NEBlocks.CHARRED_PRESSURE_PLATE.get().asItem());
        tag(ItemTags.WOODEN_DOORS).add(NEBlocks.CHARRED_DOOR.get().asItem());
        tag(ItemTags.WOODEN_TRAPDOORS).add(NEBlocks.CHARRED_TRAPDOOR.get().asItem());
        tag(Tags.Items.FENCE_GATES_WOODEN).add(NEBlocks.CHARRED_FENCE_GATE.get().asItem());
        tag(ItemTags.SIGNS).add(NEBlocks.CHARRED_SIGN.getFirst().get().asItem());
        tag(ItemTags.HANGING_SIGNS).add(NEBlocks.CHARRED_HANGING_SIGN.getFirst().get().asItem());

        tag(ItemTags.SAPLINGS).add(NEBlocks.EVOL_FUNGUS.get().asItem());
    }
}
