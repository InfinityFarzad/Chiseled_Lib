package net.akws.chiseled_lib.mixin.item;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.akws.chiseled_lib.common.interfaces.item.CustomEffectsItem;
import net.akws.chiseled_lib.common.payload.EmitterParticlePayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerEntityMixin {

    @Shadow
    public abstract Level level();

    @WrapOperation(method = "crit", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerChunkCache;sendToTrackingPlayersAndSelf(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/protocol/Packet;)V"))
    private void chiseled_lib$critParticles(ServerChunkCache instance, Entity entity, Packet<? super ClientGamePacketListener> packet, Operation<Void> original, Entity target) {
        if (entity instanceof ServerPlayer player) {
            ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);

            if (stack.getItem() instanceof CustomEffectsItem effectsItem) {
                if (effectsItem.hasCustomParticleLogic(CustomEffectsItem.ParticleType.CRIT, stack, player, level())) {
                    effectsItem.useCustomParticleLogic(CustomEffectsItem.ParticleType.CRIT, stack, player, level());
                    return;
                } else if (effectsItem.critParticles(player, stack) != null) {
                    ServerPlayNetworking.send(player, new EmitterParticlePayload(target.getId(), effectsItem.critParticles(player, stack)));
                    return;
                }
            }
        }

        original.call(instance, entity, packet);
    }

    @WrapOperation(method = "magicCrit", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerChunkCache;sendToTrackingPlayersAndSelf(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/protocol/Packet;)V"))
    private void chiseled_lib$enchantedHitParticles(ServerChunkCache instance, Entity entity, Packet<? super ClientGamePacketListener> packet, Operation<Void> original, Entity target) {
        if (entity instanceof ServerPlayer player) {
            ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);

            if (stack.getItem() instanceof CustomEffectsItem effectsItem) {
                if (effectsItem.hasCustomParticleLogic(CustomEffectsItem.ParticleType.ENCHANTED_CRIT, stack, player, level())) {
                    effectsItem.useCustomParticleLogic(CustomEffectsItem.ParticleType.ENCHANTED_CRIT, stack, player, level());
                    return;
                } else if (effectsItem.enchantedCritParticles(player, stack) != null) {
                    ServerPlayNetworking.send(player, new EmitterParticlePayload(target.getId(), effectsItem.enchantedCritParticles(player, stack)));
                    return;
                }
            }
        }

        original.call(instance, entity, packet);
    }
}
