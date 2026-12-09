package dev.arcana.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class ArcaneAmuletItem extends Item {
    static final int PARTICLE_COUNT = 30;

    public ArcaneAmuletItem(Item.Properties item) {
        super(item);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player.getCooldowns().isOnCooldown(this.getDefaultInstance())) {
            return InteractionResult.FAIL;
        }

        if (level.isClientSide()) {
            spawnParticles(level, player);

            player.addDeltaMovement(
                    player.getLookAngle().scale(0.6)
            );
        } else {
            player.getCooldowns().addCooldown(this.getDefaultInstance(), 60);
        }

        return InteractionResult.SUCCESS;
    }

    private void spawnParticles(Level level, Player player) {
        Vec3 vec3d = player.getEyePosition(1);
        Vec3 newVec3d = vec3d.add(player.getLookAngle().scale(1.5f));
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            Vec3 randomVec = new Vec3(
                    Math.random() * 2 - 1,
                    Math.random() * 2 - 1,
                    Math.random() * 2 - 1
            );

            Vec3 vec = randomVec.normalize().scale(0.8f);

            level.addParticle(ParticleTypes.WITCH,
                    newVec3d.x, newVec3d.y, newVec3d.z,
                    vec.x, vec.y, vec.z);
        }
    }
}

