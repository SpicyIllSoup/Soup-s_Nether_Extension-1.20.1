package net.spicyillsoup.netherextension.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.spicyillsoup.netherextension.NetherExtension;

import javax.annotation.Nullable;

public class EvolFungusGrower extends AbstractTreeGrower {
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE = ResourceKey.create(
            Registries.CONFIGURED_FEATURE, new ResourceLocation(NetherExtension.MOD_ID, "evol_fungus")
    );

    @Nullable
    @Override
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource random, boolean hasFlowers) {
        return TREE;
    }
}
