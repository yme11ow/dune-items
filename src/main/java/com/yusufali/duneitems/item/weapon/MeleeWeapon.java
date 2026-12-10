package com.yusufali.duneitems.item.weapon;

import com.yusufali.duneitems.DuneItems;
import com.yusufali.duneitems.utils.ModTags;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class MeleeWeapon extends SwordItem {
    private double doubleHitChance;

    public MeleeWeapon(Tier tier, Properties properties, double doubleHitChance) {
        super(tier, properties);
        this.doubleHitChance = doubleHitChance;
    }

    @Override
    public boolean onLeftClickEntity(@NotNull ItemStack stack, Player player, @NotNull Entity target) {
        if (!player.level().isClientSide && player.getRandom().nextDouble() < getTotalChance(player)) {
            player.getPersistentData().putInt("duneitems_target", target.getId());
            player.getPersistentData().putInt("duneitems_delay", 4);
        }
        return false;
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, Level level, @NotNull Entity entity, int slotId, boolean isSelected) {
        if (level.isClientSide() || !isSelected || !(entity instanceof Player player)) return;
        else {
                secondSwing(player, level);
        }
        super.inventoryTick(stack, level, entity, slotId, true);
    }

    public static void secondSwing(Player player, Level level) {
        CompoundTag data = player.getPersistentData();
        int delay = data.getInt("duneitems_delay");
        if (delay <= 0) return;

        data.putInt("duneitems_delay", delay - 1);
        if (delay == 1 && level.getEntity(data.getInt("duneitems_target")) instanceof LivingEntity living) {
            player.swing(InteractionHand.MAIN_HAND, true);
            living.invulnerableTime = 0;
            living.hurt(player.damageSources().playerAttack(player),
                    (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE));
            DuneItems.LOGGER.info("Second Hit Landed, delay={}", delay);
        }
    }

    public double getTotalChance(Player player) {
        ItemStack offhandStack = player.getItemBySlot(EquipmentSlot.OFFHAND);
        Item offHandWeapon = offhandStack.getItem();
        double chance = doubleHitChance;

        if(player.getOffhandItem().getItem() instanceof MeleeWeapon offhand) {
            chance += offhand.doubleHitChance;
        }
        return chance;
    }

    /*
    private Entity getEntity(Player player){
        double reach = player.entityInteractionRange();
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getViewVector(1.0f);
        Vec3 end = eye.add(look.scale(reach));
        AABB box = player.getBoundingBox().expandTowards(look.scale(reach)).inflate(1.0);

        EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, eye, end, box,
                e -> !e.isSpectator() && e.isPickable(),
                reach * reach);
        HitResult blockHit = player.pick(reach, 1.0f, false);
        boolean isBlock = blockHit.getType() != HitResult.Type.MISS && eye.distanceToSqr(blockHit.getLocation()) < eye.distanceToSqr(hit.getLocation());

        if (hit != null && !isBlock) {
            return hit.getEntity();
        }
        return null;
    }
    */

}
