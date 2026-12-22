package net.spicyillsoup.netherextension.block.custom;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.entity.WorldChestBlockEntity;

public class NEBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, NetherExtension.MOD_ID);

    public static final RegistryObject<BlockEntityType<WorldChestBlockEntity>> WORLD_CHEST =
            BLOCK_ENTITIES.register("world_chest", () ->
                    BlockEntityType.Builder.of(WorldChestBlockEntity::new, NEBlocks.WORLD_CHEST.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
