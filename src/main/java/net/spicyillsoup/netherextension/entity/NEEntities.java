package net.spicyillsoup.netherextension.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.NetherExtension;

public class NEEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, NetherExtension.MOD_ID);

    public static final RegistryObject<EntityType<AshenArrow>> ASHEN_ARROW = ENTITY_TYPES.register("ashen_arrow",
            () -> EntityType.Builder.<AshenArrow>of(AshenArrow::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20)
                    .build(NetherExtension.MOD_ID + ":ashen_arrow"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
