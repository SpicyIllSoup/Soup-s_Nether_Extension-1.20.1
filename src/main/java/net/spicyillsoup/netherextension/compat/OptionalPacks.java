package net.spicyillsoup.netherextension.compat;

import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.netherextension.NetherExtension;

import java.nio.file.Path;

@Mod.EventBusSubscriber(modid = NetherExtension.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class OptionalPacks {
    @SubscribeEvent
    public static void addPacks(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.SERVER_DATA) return;
        if (!NetherExtension.hasVanillaBackport()) return;

        Path root = ModList.get().getModFileById(NetherExtension.MOD_ID).getFile()
                .findResource("data/nether_extension/optional_packs/vanillabackport");
        Pack pack = Pack.readMetaAndCreate(
                "netherextension_vanillabackport",
                Component.literal("Nether Extension + Vanilla Backport"),
                true,
                id -> new PathPackResources(id, root, true),
                PackType.SERVER_DATA,
                Pack.Position.TOP,
                PackSource.BUILT_IN);
        event.addRepositorySource(consumer -> consumer.accept(pack));
    }
}