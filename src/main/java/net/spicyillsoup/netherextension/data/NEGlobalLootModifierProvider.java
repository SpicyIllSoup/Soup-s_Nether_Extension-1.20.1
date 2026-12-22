package net.spicyillsoup.netherextension.data;


import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.item.NEItems;
import net.spicyillsoup.netherextension.loot.AddItemModifier;

public class NEGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public NEGlobalLootModifierProvider(PackOutput output) {
        super(output, NetherExtension.MOD_ID);
    }

    @Override
    protected void start() {
        add("gallopede_shell_from_ruined_portal", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(new ResourceLocation("chests/ruined_portal")).build()}, NEItems.GALLOPEDE_SHELL.get()));
    }
}
