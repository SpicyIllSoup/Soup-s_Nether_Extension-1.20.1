package net.spicyillsoup.netherextension;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class NETags {
    public static final TagKey<Block> NETHER_VEGETATION =
            TagKey.create(Registries.BLOCK, new ResourceLocation(NetherExtension.MOD_ID,"nether_vegetation"));
    public static final TagKey<Block> HEAT_SOURCES =
            TagKey.create(Registries.BLOCK, new ResourceLocation(NetherExtension.MOD_ID, "heat_sources"));
    public static final TagKey<Item> SHROOMJUICE =
            TagKey.create(Registries.ITEM, new ResourceLocation(NetherExtension.MOD_ID, "shroomjuice"));
}
