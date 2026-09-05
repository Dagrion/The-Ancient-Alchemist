package net.dagrion.ancient_alchemist.item.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EternalCarrotItem extends Item {

    public EternalCarrotItem(Properties properties) {
        super(properties);
    }
    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack copy = stack.copy();
        super.finishUsingItem(copy, level, entity);
        return stack;
    }
}
