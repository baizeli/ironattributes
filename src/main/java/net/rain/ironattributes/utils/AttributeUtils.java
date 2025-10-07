package net.rain.ironattributes.utils;

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.rain.ironattributes.attributes.ModAttributes;

import java.util.Collection;

public class AttributeUtils {

   /**
    * 获取魔力消耗的加法值（直接增加的数值）
    */
   public static double getManaCostAdd(Player player){
       AttributeInstance attribute = player.getAttribute(ModAttributes.MANA_COST.get());
       return attribute != null ? attribute.getValue() : 0.0;
   }
   
   /**
    * 获取法术暴击率
    */
   public static double getSpellCritRate(Player player){
       AttributeInstance attribute = player.getAttribute(ModAttributes.SPELL_CIRT_RATE.get());
       return attribute != null ? attribute.getValue() : 0.0;
   }
   
   /**
    * 获取魔法伤害的加法值（直接增加的数值）
    */
   public static double getMagicDamageAdd(Player player){
       AttributeInstance attribute = player.getAttribute(ModAttributes.MAGIC_DAMAGE.get());
       return attribute != null ? attribute.getValue() : 0.0;
   }
   
   /**
    * 获取魔力消耗的乘法倍率（来自百分比修饰符）
    */
   public static double getManaCostMultiplier(Player player){
       AttributeInstance attribute = player.getAttribute(ModAttributes.MANA_COST.get());
       if (attribute == null) return 1.0;
       
       // 计算所有百分比修饰符的总和
       double multiplier = 1.0;
       Collection<AttributeModifier> modifiers = attribute.getModifiers();
       for (AttributeModifier modifier : modifiers) {
           if (modifier.getOperation() == AttributeModifier.Operation.MULTIPLY_BASE || 
               modifier.getOperation() == AttributeModifier.Operation.MULTIPLY_TOTAL) {
               multiplier += modifier.getAmount();
           }
       }
       return multiplier;
   }
   
   /**
    * 获取魔法伤害的乘法倍率（来自百分比修饰符）
    */
   public static double getMagicDamageMultiplier(Player player){
       AttributeInstance attribute = player.getAttribute(ModAttributes.MAGIC_DAMAGE.get());
       if (attribute == null) return 1.0;
       
       // 计算所有百分比修饰符的总和
       double multiplier = 1.0;
       Collection<AttributeModifier> modifiers = attribute.getModifiers();
       for (AttributeModifier modifier : modifiers) {
           if (modifier.getOperation() == AttributeModifier.Operation.MULTIPLY_BASE || 
               modifier.getOperation() == AttributeModifier.Operation.MULTIPLY_TOTAL) {
               multiplier += modifier.getAmount();
           }
       }
       return multiplier;
   }
   
   /**
    * 计算最终的魔力消耗
    */
   public static double calculateFinalManaCost(double baseCost, Player player) {
       double addValue = getManaCostAdd(player);
       double multiplier = getManaCostMultiplier(player);
       return (baseCost + addValue) * multiplier;
   }
   
   /**
    * 计算最终的魔法伤害
    */
   public static double calculateFinalMagicDamage(double baseDamage, Player player) {
       double addValue = getMagicDamageAdd(player);
       double multiplier = getMagicDamageMultiplier(player);
       return (baseDamage + addValue) * multiplier;
   }
}