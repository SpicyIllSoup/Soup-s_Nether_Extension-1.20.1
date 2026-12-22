package net.spicyillsoup.netherextension.event;

import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.netherextension.NETags;
import net.spicyillsoup.netherextension.NetherExtension;

@Mod.EventBusSubscriber(modid = NetherExtension.MOD_ID)
public class BoneMealHandler {

    @SubscribeEvent
    public static void onBonemeal(BonemealEvent event) {
        if (event.getStack().is(Items.BONE_MEAL) && event.getBlock().is(NETags.NETHER_VEGETATION)) {
            event.setCanceled(true);
        }
    }
}
