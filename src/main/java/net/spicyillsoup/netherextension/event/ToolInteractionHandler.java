package net.spicyillsoup.netherextension.event;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;
import org.apache.commons.lang3.ObjectUtils;

@Mod.EventBusSubscriber(modid = NetherExtension.MOD_ID)
public class ToolInteractionHandler {

    @SubscribeEvent
    public static void onToolModification(BlockEvent.BlockToolModificationEvent event) {
        BlockState state = event.getState();
        ToolAction action = event.getToolAction();

        NEBlocks ModBlocks;
        if (action == ToolActions.SHOVEL_FLATTEN) {
            if (state.is(Blocks.CRIMSON_NYLIUM)) {
                event.setFinalState(NEBlocks.CRIMSON_NYLIUM_PATH.get().defaultBlockState());
            } else if (state.is(Blocks.WARPED_NYLIUM)) {
                event.setFinalState(NEBlocks.WARPED_NYLIUM_PATH.get().defaultBlockState());
            }
        } else if (action == ToolActions.AXE_STRIP) {
            Block stripped = null;
            if (state.is(NEBlocks.EVOL_STEM.get())) {
                stripped = NEBlocks.STRIPPED_EVOL_STEM.get();
            } else if (state.is(NEBlocks.EVOL_HYPHAE.get())) {
                stripped = NEBlocks.STRIPPED_EVOL_HYPHAE.get();
            }
            if (stripped != null) {
                event.setFinalState(stripped.defaultBlockState().setValue(RotatedPillarBlock.AXIS,
                        state.getValue(RotatedPillarBlock.AXIS)));
            }
        }
    }
}