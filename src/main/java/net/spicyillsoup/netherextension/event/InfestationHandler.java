package net.spicyillsoup.netherextension.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.NETags;
import net.spicyillsoup.netherextension.effect.InfestedEffect;
import net.spicyillsoup.netherextension.effect.NEEffects;

@Mod.EventBusSubscriber(modid = NetherExtension.MOD_ID)
public class InfestationHandler {

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide || event.getAmount() <= 0) return;
        if (entity.hasEffect(NEEffects.INFESTED.get())) {
            InfestedEffect.infest(entity, event.getAmount());
        }
    }

    @SubscribeEvent
    public static void onItemFinished(LivingEntityUseItemEvent.Finish event) {
        LivingEntity entity = event.getEntity();
        if (!entity.level().isClientSide && event.getItem().is(NETags.SHROOMJUICE)) {
            entity.removeEffect(NEEffects.INFESTED.get());
        }
    }
}
