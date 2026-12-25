package net.spicyillsoup.netherextension.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.HugeFungusConfiguration;
import net.spicyillsoup.netherextension.block.NEBlocks;

public class InvertedHugeFungusFeature extends Feature<HugeFungusConfiguration> {

    public InvertedHugeFungusFeature(Codec<HugeFungusConfiguration> codec) {
        super(codec);
    }

    private void placeInvertedHat(
            WorldGenLevel level,
            RandomSource random,
            HugeFungusConfiguration config,
            BlockPos stemTip,
            boolean large
    ) {
        int hatHeight = 3 + random.nextInt(2); // 3 o 4 capas como en vanilla
        int maxRadius = large ? 4 : 3;

        // i = 0 es la capa más pegada al techo (más ancha); i = hatHeight es la punta inferior (más estrecha)
        for (int i = 0; i <= hatHeight; i++) {
            int yOffset = -i;

            // Perfil escalonado tipo domo/campana (evita el efecto "disco" plano)
            int radius;
            if (i == 0) {
                radius = Math.max(2, maxRadius - 1);
            } else if (i < hatHeight - 1) {
                radius = maxRadius;
            } else if (i == hatHeight - 1) {
                radius = Math.max(1, maxRadius - 2);
            } else {
                radius = 1;
            }

            int radiusSq = radius * radius;
            int innerRadiusSq = Math.max(0, (radius - 1) * (radius - 1));

            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    int distSq = dx * dx + dz * dz;

                    // Silueta redondeada en vez de cuadrado con esquinas cortadas
                    if (distSq > radiusSq + (large ? 1 : 0)) continue;

                    // En la punta inferior, solo cruz/centro para rematar como cúpula
                    if (i == hatHeight && (Math.abs(dx) + Math.abs(dz)) > 1) continue;

                    BlockPos pos = stemTip.offset(dx, yOffset, dz);
                    if (!isReplaceable(level, pos, config)) continue;

                    boolean isEdge = distSq >= innerRadiusSq;
                    boolean isRim = isEdge && i > 0 && i < hatHeight;

                    BlockState stateToPlace = config.hatState;
                    if (isRim && random.nextFloat() < 0.14F) {
                        stateToPlace = config.decorState; // shroomlight incrustada en el borde
                    }

                    this.setBlock(level, pos, stateToPlace);

                    // Goteo/borde colgante tipo vanilla (invertido hacia abajo en el borde)
                    if (isEdge && i == 1 && random.nextFloat() < 0.35F) {
                        BlockPos dropPos = pos.below();
                        if (isReplaceable(level, dropPos, config)) {
                            this.setBlock(level, dropPos, config.hatState);
                        }
                    }
                }
            }
        }

        // Pequeño núcleo de luz (shroomlight) cerca de la unión con el tallo, como en vanilla
        BlockPos coreLightPos = stemTip.above();
        if (random.nextFloat() < 0.5F && isReplaceable(level, coreLightPos, config)) {
            this.setBlock(level, coreLightPos, config.decorState);
        }
    }

    @Override
    public boolean place(FeaturePlaceContext<HugeFungusConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        HugeFungusConfiguration config = context.config();

        BlockPos basePos = origin.above();
        if (!level.getBlockState(basePos).is(config.validBaseState.getBlock())) {
            return false;
        }

        int height = 4 + random.nextInt(9);
        if (origin.getY() - height <= level.getMinBuildHeight() + 1) {
            return false;
        }

        BlockState stemState = config.stemState;
        if (stemState.hasProperty(BlockStateProperties.AXIS)) {
            stemState = stemState.setValue(BlockStateProperties.AXIS, Direction.Axis.Y);
        }

        for (int i = 0; i < height; i++) {
            BlockPos stemPos = origin.below(i);
            if (isReplaceable(level, stemPos, config)) {
                this.setBlock(level, stemPos, stemState);
            }
        }

        BlockPos capOrigin = origin.below(height);
        boolean large = config.hatState.is(NEBlocks.EVOL_WART_BLOCK.get()) && random.nextFloat() < 0.15F;
        placeInvertedHat(level, random, config, capOrigin, large);

        ShroomstemPlacer.hang(
                level,
                random,
                origin.offset(-7, -height - 6, -7),
                origin.offset(7, 0, 7),
                true
        );

        return true;
    }

    private boolean isReplaceable(WorldGenLevel level, BlockPos pos, HugeFungusConfiguration config) {
        BlockState state = level.getBlockState(pos);
        return state.canBeReplaced() || config.replaceableBlocks.test(level, pos);
    }
}
