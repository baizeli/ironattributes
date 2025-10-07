package net.rain.ironattributes.attributes;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.rain.ironattributes.attributes.ModAttributes;

@Mod.EventBusSubscriber(modid = "spellbooks_attributes_reforged", bus = Mod.EventBusSubscriber.Bus.MOD)
public class AttributeInitializer {
    
   @SubscribeEvent
    public static void onEntityAttributeModification(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ModAttributes.MANA_COST.get(), 1.0D);
        event.add(EntityType.PLAYER, ModAttributes.MAGIC_DAMAGE.get(), 1.0D);
        event.add(EntityType.PLAYER, ModAttributes.SPELL_CIRT_RATE.get(), 0.1D);
    }
}