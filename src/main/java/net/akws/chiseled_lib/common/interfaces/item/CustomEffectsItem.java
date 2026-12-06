package net.akws.chiseled_lib.common.interfaces.item;

import net.akws.chiseled_lib.common.item.component.ItemHighlightComponent;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public interface CustomEffectsItem {

    default boolean hasCustomParticleLogic(ParticleType particleType, ItemStack stack, Player player, Level level) {
        return false;
    }

    default void useCustomParticleLogic(ParticleType particleType, ItemStack stack, Player player, Level level) {}

    default net.minecraft.sounds.SoundEvent critSound(Player attacker, ItemStack stack) {
        return null;
    }

    default SoundEvent sweepSound(Player attacker, ItemStack stack) {
        return null;
    }

    default SoundEvent knockbackSound(Player attacker, ItemStack stack) {
        return null;
    }

    default SoundEvent strongSound(Player attacker, ItemStack stack) {
        return null;
    }

    default SoundEvent weakSound(Player attacker, ItemStack stack) {
        return null;
    }

    default ParticleOptions critParticles(Player attacker, ItemStack stack) {
        return null;
    }

    default ParticleOptions enchantedCritParticles(Player attacker, ItemStack stack) {
        return null;
    }

    default ParticleOptions sweepParticles(Player attacker, ItemStack stack) {
        return null;
    }

    default boolean swingHand(LivingEntity attacker, ItemStack stack) {return true;}

    enum ParticleType {
        CRIT,
        ENCHANTED_CRIT,
        SWEEP
    }
}
