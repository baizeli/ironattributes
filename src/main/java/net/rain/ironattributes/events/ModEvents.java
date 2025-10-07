package net.rain.ironattributes.events;

import io.redspace.ironsspellbooks.api.events.SpellDamageEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraft.client.particle.CritParticle;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.client.Minecraft;
import io.redspace.ironsspellbooks.api.events.SpellOnCastEvent;
import net.rain.ironattributes.utils.PlayerUtils;
import net.minecraftforge.fml.common.Mod;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import io.redspace.ironsspellbooks.api.events.SpellPreCastEvent;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.rain.ironattributes.utils.AttributeUtils;
import net.minecraft.ChatFormatting;
import net.rain.ironattributes.IronAttribute;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import java.util.Random;

@Mod.EventBusSubscriber(modid = IronAttribute.MODID)
public class ModEvents {
   private static final Random RANDOM = new Random();
   
   @SubscribeEvent
   public static void onCast(SpellOnCastEvent event) {
       if(event.getEntity() instanceof Player){
           Player player = (Player) event.getEntity();
           AbstractSpell casting = SpellRegistry.getSpell(event.getSpellId());
           
           float baseManaCost = (float)casting.getManaCost(event.getSpellLevel());
           float finalManaCost = (float)AttributeUtils.calculateFinalManaCost(baseManaCost, player);
           
           event.setManaCost((int)finalManaCost);
       }
   }
   
   @SubscribeEvent
   public static void onSpellDamage(LivingHurtEvent e) {
       if(e.getSource().getEntity() instanceof Player && e.getSource() instanceof SpellDamageSource){
           Player player = (Player) e.getSource().getEntity();
           float baseDamage = e.getAmount();
           float finalDamage = (float)AttributeUtils.calculateFinalMagicDamage(baseDamage, player);
           
           e.setAmount(finalDamage);
       }
   }
   
   @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLivingHurt(LivingHurtEvent e) {
        DamageSource damageSource = e.getSource();
        
        if (damageSource.getEntity() instanceof Player attacker && damageSource instanceof SpellDamageSource) {
            double critRate = AttributeUtils.getSpellCritRate(attacker);
            
            if (critRate > 0.0D) {
                double randomValue = RANDOM.nextDouble(); 
                
                if (randomValue < critRate) {
                    float originalDamage = e.getAmount();
                    float critDamage = (float) (originalDamage * 1.5);
                    
                    e.setAmount(critDamage);
                    
                    apothCrit(e.getEntity().getId());
                }
            }
        }
    }
   
   
   @SubscribeEvent
   public static void onPreCast(SpellPreCastEvent event) {
     if(event.getEntity() instanceof Player){
         Player player = (Player) event.getEntity();
         MagicData data = MagicData.getPlayerMagicData(player);
         AbstractSpell casting = SpellRegistry.getSpell(event.getSpellId());
         
         float baseManaCost = (float)casting.getManaCost(event.getSpellLevel());
         float finalManaCost = (float)AttributeUtils.calculateFinalManaCost(baseManaCost, player);
     
         if (data.getMana() < finalManaCost) {
             event.setCanceled(true);
             PlayerUtils.sendActionBar(
                 player,
                 Component.translatable("ui.irons_spellbooks.cast_error_mana", 
                     casting.getDisplayName(player))
                     .withStyle(ChatFormatting.RED)
             );
         }
     }
   }
   
   public static void apothCrit(int entityId) {
        Entity entity = Minecraft.getInstance().level.getEntity(entityId);
        if (entity != null && entity.level().isClientSide()) {
            Minecraft.getInstance().particleEngine.createTrackingEmitter(entity, ParticleTypes.CRIT);
        }
    }
}