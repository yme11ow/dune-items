package com.yusufali.duneitems.item.weapon;

import com.yusufali.duneitems.DuneItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class Knife extends MeleeWeapon{
    public Knife(Tier tier, Properties properties, double doubleHitChance) {
        super(tier, properties, doubleHitChance);
    }

    public static ItemAttributeModifiers createAttributes(Tier tier, int attackDamage, float attackSpeed, double reach){
        return MeleeWeapon.createAttributes(tier, attackDamage, attackSpeed)
                .withModifierAdded(Attributes.ENTITY_INTERACTION_RANGE,
                        new AttributeModifier(
                                ResourceLocation.fromNamespaceAndPath(DuneItems.MODID, "weapon_entity_reach"),
                                reach,
                                AttributeModifier.Operation.ADD_VALUE
                        ), EquipmentSlotGroup.MAINHAND
                );
    }

}
