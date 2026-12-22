package net.spicyillsoup.netherextension.client;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.spicyillsoup.netherextension.NetherExtension;
import net.spicyillsoup.netherextension.entity.AshenArrow;

public class AshenArrowRenderer extends ArrowRenderer<AshenArrow> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(NetherExtension.MOD_ID, "textures/entity/projectiles/ashen_arrow.png");

    public AshenArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(AshenArrow entity) {
        return TEXTURE;
    }
}
