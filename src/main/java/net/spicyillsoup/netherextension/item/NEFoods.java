package net.spicyillsoup.netherextension.item;

import net.minecraft.world.food.FoodProperties;

public class NEFoods {
    public static final FoodProperties RIBS = new FoodProperties.Builder().nutrition(3)
            .saturationMod(0.3F).meat().build();
    public static final FoodProperties COOKED_RIBS = new FoodProperties.Builder().nutrition(8)
            .saturationMod(0.8F).meat().build();
    public static final FoodProperties SHROOMFRUIT = new FoodProperties.Builder().nutrition(2)
            .saturationMod(0.1F).fast().build();
    public static final FoodProperties SHROOMJUICE = new FoodProperties.Builder().nutrition(4)
            .saturationMod(0.2F).alwaysEat().fast().build();
    public static final FoodProperties TWISTED_SHROOMFRUIT = new FoodProperties.Builder().nutrition(2)
            .saturationMod(0.1F).fast().build();
    public static final FoodProperties TWISTED_SHROOMJUICE = new FoodProperties.Builder().nutrition(4)
            .saturationMod(0.2F).alwaysEat().fast().build();
    public static final FoodProperties INDIGO_SHROOMFRUIT = new FoodProperties.Builder().nutrition(2)
            .saturationMod(0.1F).fast().build();
    public static final FoodProperties INDIGO_SHROOMJUICE = new FoodProperties.Builder().nutrition(4)
            .saturationMod(0.2F).alwaysEat().fast().build();
}
