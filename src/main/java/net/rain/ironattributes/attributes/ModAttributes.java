package net.rain.ironattributes.attributes;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES = 
        DeferredRegister.create(ForgeRegistries.ATTRIBUTES, "spellbooks_attributes_reforged");

    public static final RegistryObject<Attribute> MANA_COST = ATTRIBUTES.register("mana_cost",
        () -> new RangedAttribute("attribute.name.irons_cost_mana_set", 1.0D, 1.0D, 1999999999.0D)
            .setSyncable(true));
    public static final RegistryObject<Attribute> MAGIC_DAMAGE = ATTRIBUTES.register("magic_damage",
        () -> new RangedAttribute("attribute.name.irons_magic_damage", 1.0D, 1.0D, 19999999.0D)
            .setSyncable(true));
    public static final RegistryObject<Attribute> SPELL_CIRT_RATE = ATTRIBUTES.register("spell_cirt_rate",
        () -> new RangedAttribute("attribute.name.spell_cirt_rate", 0.1D, 0.1D, 1.0D)
            .setSyncable(true));

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }
}