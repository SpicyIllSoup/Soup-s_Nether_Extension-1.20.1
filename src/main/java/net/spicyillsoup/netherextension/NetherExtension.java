package net.spicyillsoup.netherextension;

import com.mojang.logging.LogUtils;
import com.teamabnormals.blueprint.core.registry.BlueprintBoatTypes;
import com.teamabnormals.blueprint.core.util.DataUtil;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.block.custom.NEBlockEntities;
import net.spicyillsoup.netherextension.effect.NEEffects;
import net.spicyillsoup.netherextension.entity.AshenArrow;
import net.spicyillsoup.netherextension.entity.NEEntities;
import net.spicyillsoup.netherextension.item.CreativeTab;
import net.spicyillsoup.netherextension.item.NEItems;
import net.spicyillsoup.netherextension.loot.NELootModifiers;
import net.spicyillsoup.netherextension.worldgen.NEFeatures;
import org.slf4j.Logger;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(NetherExtension.MOD_ID)
public class NetherExtension
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "nether_extension";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final String VANILLA_BACKPORT_ID = "vanillabackport";

    public static boolean hasVanillaBackport() {
        return ModList.get().isLoaded(VANILLA_BACKPORT_ID);
    }

    public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);

    public NetherExtension(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        CreativeTab.register(modEventBus);
        NEBlocks.register(modEventBus);
        NEItems.register(modEventBus);
        NEBlockEntities.register(modEventBus);
        NEEntities.register(modEventBus);
        NEEffects.register(modEventBus);
        NELootModifiers.register(modEventBus);
        BlueprintBoatTypes.registerType(NEItems.CHARRED_BOAT_TYPE,
                NEItems.CHARRED_BOAT, NEItems.CHARRED_CHEST_BOAT,
                NEBlocks.CHARRED_PLANKS, false);
        NEFeatures.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        //context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        DispenserBlock.registerBehavior(NEItems.ASHEN_ARROW.get(), new AbstractProjectileDispenseBehavior() {
            @Override
            protected Projectile getProjectile(Level level, Position position, ItemStack stack) {
                AshenArrow arrow = new AshenArrow(level, position.x(), position.y(), position.z());
                arrow.pickup = AbstractArrow.Pickup.ALLOWED;
                return arrow;
            }
        });
        event.enqueueWork(() -> {
            DataUtil.addMix(Potions.AWKWARD, NEItems.WARPED_SPORES.get(), NEEffects.INFESTED_POTION.get());
            DataUtil.addMix(NEEffects.INFESTED_POTION.get(), Items.REDSTONE, NEEffects.LONG_INFESTED_POTION.get());

            DataUtil.registerCompostable(NEItems.SHROOMFRUIT.get(), 0.65F);
            DataUtil.registerCompostable(NEItems.TWISTED_SHROOMFRUIT.get(), 0.65F);
            DataUtil.registerCompostable(NEItems.WARPED_WART.get(), 0.3F);
            DataUtil.registerCompostable(NEItems.WARPED_SPORES.get(), 0.3F);
        });
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
        }
    }
}
