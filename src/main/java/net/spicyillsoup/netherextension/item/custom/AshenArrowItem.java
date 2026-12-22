package net.spicyillsoup.netherextension.item.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.spicyillsoup.netherextension.entity.AshenArrow;

public class AshenArrowItem extends ArrowItem {
    public AshenArrowItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter) {
        return new AshenArrow(level, shooter);
    }
}
