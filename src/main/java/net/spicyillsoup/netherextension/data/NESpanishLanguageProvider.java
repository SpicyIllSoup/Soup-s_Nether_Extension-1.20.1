package net.spicyillsoup.netherextension.data;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import net.spicyillsoup.netherextension.block.NEBlocks;
import net.spicyillsoup.netherextension.item.NEItems;

public class NESpanishLanguageProvider extends LanguageProvider {

    public NESpanishLanguageProvider(PackOutput output, String modId) {
        super(output, modId, "es_mx");
    }

    @Override
    protected void addTranslations() {
        addBlock(NEBlocks.BLACK_ASH_BLOCK, "Bloque de ceniza negra");
        addBlock(NEBlocks.ASHEN_NETHER_BRICKS, "Ladrillos del Nether negros");
        addBlock(NEBlocks.ASHEN_NETHER_BRICKS_STAIRS, "Escaleras de ladrillos del Nether negros");
        addBlock(NEBlocks.ASHEN_NETHER_BRICKS_SLAB, "Losa de ladrillos del Nether negros");
        addBlock(NEBlocks.ASHEN_NETHER_BRICKS_WALL, "Pared de ladrillos del Nether negros");
        addBlock(NEBlocks.ASHEN_NETHER_BRICKS_FENCE, "Valla de ladrillos del Nether negros");
        addBlock(NEBlocks.CHISELED_ASHEN_NETHER_BRICKS, "Ladrillos del Nether negros grabados");
        addBlock(NEBlocks.CRACKED_ASHEN_NETHER_BRICKS, "Ladrillos del Nether negros rotos");
        addBlock(NEBlocks.CHISELED_CRIMSON_NETHER_BRICKS, "Ladrillos del Nether rojos grabados");
        addBlock(NEBlocks.CRACKED_CRIMSON_NETHER_BRICKS, "Ladrillos del Nether rojos rotos");
        addBlock(NEBlocks.CRIMSON_NETHER_BRICKS_FENCE, "Valla de ladrillos del Nether rojos");
        addBlock(NEBlocks.WARPED_NETHER_BRICKS, "Ladrillos del Nether azules");
        addBlock(NEBlocks.WARPED_NETHER_BRICKS_WALL, "Pared de ladrillos del Nether azules");
        addBlock(NEBlocks.WARPED_NETHER_BRICKS_STAIRS, "Escaleras de ladrillos del Nether azules");
        addBlock(NEBlocks.WARPED_NETHER_BRICKS_SLAB, "Losa de ladrillos del Nether azules");
        addBlock(NEBlocks.WARPED_NETHER_BRICKS_FENCE, "Valla de ladrillos del Nether azules");
        addBlock(NEBlocks.CHISELED_WARPED_NETHER_BRICKS, "Ladrillos del Nether azules grabados");
        addBlock(NEBlocks.CRACKED_WARPED_NETHER_BRICKS, "Ladrillos del Nether azules rotos");
        addBlock(NEBlocks.BOOMSTONE, "Piedra explosiva");
        addBlock(NEBlocks.POLISHED_NETHERRACK, "Netherrack pulida");
        addBlock(NEBlocks.POLISHED_NETHERRACK_STAIRS, "Escaleras de netherrack pulida");
        addBlock(NEBlocks.POLISHED_NETHERRACK_SLAB, "Losa de netherrack pulida");
        addBlock(NEBlocks.POLISHED_NETHERRACK_WALL, "Pared de netherrack pulida");
        addBlock(NEBlocks.CHISELED_POLISHED_NETHERRACK, "Netherrack pulida grabada");
        addBlock(NEBlocks.CHISELED_GLOWSTONE, "Piedra luminosa grabada");
        addBlock(NEBlocks.POLISHED_GLOWSTONE, "Piedra luminosa pulida");
        addBlock(NEBlocks.CHISELED_POLISHED_GLOWSTONE, "Piedra luminosa pulida grabada");
        addBlock(NEBlocks.EVOL_WART_BLOCK, "Bloque de verrugas evolutivas");
        addBlock(NEBlocks.EVOL_NYLIUM, "Nilio evolutivo");
        addBlock(NEBlocks.EVOL_FUNGUS, "Hongo evolutivo");
        addBlock(NEBlocks.TWISTED_SHROOMLIGHT, "Hongo luminoso distorsionado");
        addBlock(NEBlocks.TWISTED_SHROOMFRUIT_CRATE, "Caja de frutongo distorsionado");
        addBlock(NEBlocks.HOLLOW_TWISTED_SHROOMLIGHT, "Hongo luminoso distorsionado hueco");
        addBlock(NEBlocks.HOLLOW_SHROOMLIGHT, "Hongo luminoso hueco");
        addBlock(NEBlocks.SHROOMFRUIT_CRATE, "Caja de frutongo");
        addBlock(NEBlocks.SHROOMLAMP, "Lámpongo");
        addBlock(NEBlocks.SHROOMSTEM, "Tallongo");
        addBlock(NEBlocks.TWISTED_SHROOMLAMP, "Lámpongo distorsionado");
        addBlock(NEBlocks.TWISTED_SHROOMSTEM, "Tallongo distorsionado");
        addBlock(NEBlocks.RAW_IGNITE, "Ignitio en bruto");
        addBlock(NEBlocks.IGNITE_BLOCK, "Bloque de ignitio");
        addBlock(NEBlocks.IGNITE_PILLAR, "Pilar de ignitio");
        addBlock(NEBlocks.IGNITE_TILES, "Azulejos de ignitio");
        addBlock(NEBlocks.IGNITE_BARS, "Barras de ignitio");
        addBlock(NEBlocks.CHISELED_IGNITE_TILES, "Azulejos de ignitio grabados");
        addBlock(NEBlocks.HEATED_RAW_IGNITE, "Ignitio en bruto calentado");
        addBlock(NEBlocks.HEATED_IGNITE_BLOCK, "Bloque de ignitio calentado");
        addBlock(NEBlocks.HEATED_IGNITE_PILLAR, "Pilar de ignitio calentado");
        addBlock(NEBlocks.HEATED_IGNITE_TILES, "Azulejos de ignitio calentados");
        addBlock(NEBlocks.HEATED_IGNITE_BARS, "Barras de ignitio calentadas");
        addBlock(NEBlocks.HEATED_CHISELED_IGNITE_TILES, "Azulejos de ignitio grabados calentados");
        addBlock(NEBlocks.GLOWING_OBSIDIAN, "Obsidiana brillante");
        addBlock(NEBlocks.CHARRED_PLANKS, "Tablones chamuscados");
        addBlock(NEBlocks.CHARRED_STAIRS, "Escaleras chamuscadas");
        addBlock(NEBlocks.CHARRED_SLAB, "Losa chamuscada");
        addBlock(NEBlocks.CHARRED_FENCE, "Valla chamuscada");
        addBlock(NEBlocks.CHARRED_FENCE_GATE, "Puerta de valla chamuscada");
        addBlock(NEBlocks.CHARRED_BUTTON, "Botón chamuscado");
        addBlock(NEBlocks.CHARRED_PRESSURE_PLATE, "Placa de presión chamuscada");
        addBlock(NEBlocks.CHARRED_DOOR, "Puerta chamuscada");
        addBlock(NEBlocks.CHARRED_TRAPDOOR, "Trampilla chamuscada");
        addBlock(NEBlocks.WITHER_BONE_BLOCK, "Bloque de huesos de wither");
        addBlock(NEBlocks.CRIMSON_NYLIUM_PATH, "Camino de nilio carmesí");
        addBlock(NEBlocks.WARPED_NYLIUM_PATH, "Camino de nilio distorsionado");
        addBlock(NEBlocks.WORLD_CHEST, "Cofre mundial");
        addBlock(NEBlocks.CRIMSON_ROOT_THATCH, "Paja de raíces carmesí");
        addBlock(NEBlocks.CRIMSON_ROOT_THATCH_STAIRS, "Escaleras de paja de raíces carmesí");
        addBlock(NEBlocks.CRIMSON_ROOT_THATCH_SLAB, "Losa de paja de raíces carmesí");
        addBlock(NEBlocks.WARPED_ROOT_THATCH, "Paja de raíces distorsionadas");
        addBlock(NEBlocks.WARPED_ROOT_THATCH_STAIRS, "Escaleras de paja de raíces distorsionadas");
        addBlock(NEBlocks.WARPED_ROOT_THATCH_SLAB, "Losa de paja de raíces distorsionadas");
        addBlock(NEBlocks.BASALT_FUMAROLE, "Fumarola de basalto");
        addBlock(NEBlocks.BLACKSTONE_FUMAROLE, "Fumarola de piedra negra");
        addBlock(NEBlocks.NETHERRACK_FUMAROLE, "Fumarola de netherrack");
        addBlock(NEBlocks.WARPED_WART_SACK, "Saco de verrugas distorsionadas");
        addBlock(NEBlocks.WARPED_WART, "Verruga distorsionada");

        addItem(NEItems.BLACK_ASH, "Ceniza negra");
        addItem(NEItems.IGNITE_INGOT, "Lingote de ignitio");
        addItem(NEItems.IGNITE_NUGGET, "Pepita de ignitio");
        addItem(NEItems.STRIDER_BUCKET, "Cubeta con strider");
        addItem(NEItems.RIBS, "Costillas");
        addItem(NEItems.COOKED_RIBS, "Costillas cocinadas");
        addItem(NEItems.SHROOMFRUIT, "Frutongo");
        addItem(NEItems.SHROOMJUICE, "Jugo de frutongo");
        addItem(NEItems.TWISTED_SHROOMFRUIT, "Frutongo distorsionado");
        addItem(NEItems.TWISTED_SHROOMJUICE, "Jugo de frutongo distorsionado");
        addItem(NEItems.GALLOPEDE_SHELL, "Caparazón de gallopede");
        addItem(NEItems.GALLOPEDE_SHELL_HELMET, "Casco de caparazón de gallopede");
        addItem(NEItems.HOGLIN_TUSK, "Colmillo de hoglin");
        addItem(NEItems.WARPED_WART, "Verruga distorsionada");
        addItem(NEItems.WARPED_SPORES, "Esporas distorsionadas");
        addItem(NEItems.WITHER_BONE, "Hueso de wither");
        addItem(NEItems.WITHER_BONE_MEAL, "Hueso molido de wither");
        addItem(NEItems.CHARRED_BOAT, "Bote chamuscado");
        addItem(NEItems.CHARRED_CHEST_BOAT, "Bote chamuscado con cofre");
        addItem(NEItems.ASHEN_ARROW, "Flecha en cenizas");

        add("effect.nether_extension.infested", "Infestado");
        add("item.minecraft.potion.effect.infested", "Poción de infestado");
        add("item.minecraft.splash_potion.effect.infested", "Poción arrojadiza de infestado");
        add("item.minecraft.lingering_potion.effect.infested", "Poción persistente de infestado");
        add("item.minecraft.tipped_arrow.effect.infested", "Flecha de infestado");

        add("container.nether_extension.world_chest", "Cofre mundial");

        add("creativetab.mod_tab", "Nether Extension");
    }
}
