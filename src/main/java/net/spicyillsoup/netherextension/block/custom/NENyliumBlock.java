package net.spicyillsoup.netherextension.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.NyliumBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.spicyillsoup.netherextension.NetherExtension;

import java.util.List;

public class NENyliumBlock extends NyliumBlock {

    public record Growth(ResourceKey<ConfiguredFeature<?, ?>> feature, int oneIn) {
        public static Growth of(String path, int oneIn) {
            return new Growth(ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    new ResourceLocation(NetherExtension.MOD_ID, path)), oneIn);
        }
    }

    private final List<Growth> growths;

    public NENyliumBlock(Properties properties, List<Growth> growths) {
        super(properties);
        this.growths = growths;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos above = pos.above();
        ChunkGenerator generator = level.getChunkSource().getGenerator();
        Registry<ConfiguredFeature<?, ?>> features = level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE);

        for (Growth growth : growths) {
            if (growth.oneIn() <= 1 || random.nextInt(growth.oneIn()) == 0) {
                features.getHolder(growth.feature())
                        .ifPresent(holder -> holder.value().place(level, generator, random, above));
            }
        }
    }
}
