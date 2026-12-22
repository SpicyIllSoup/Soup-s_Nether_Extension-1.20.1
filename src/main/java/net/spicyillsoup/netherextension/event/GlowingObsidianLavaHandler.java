package net.spicyillsoup.netherextension.event;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;

@Mod.EventBusSubscriber(modid = NetherExtension.MOD_ID)
public class GlowingObsidianLavaHandler {
    private static final int MAX_Y = 10;

    @SubscribeEvent
    public static void onFluidPlaceBlock(BlockEvent.FluidPlaceBlockEvent event) {
        if (!event.getNewState().is(Blocks.OBSIDIAN)) return;
        if (!(event.getLevel() instanceof Level level) || level.dimension() != Level.OVERWORLD) return;
        if (event.getPos().getY() > MAX_Y) return;

        event.setNewState(NEBlocks.GLOWING_OBSIDIAN.get().defaultBlockState());
    }
}
