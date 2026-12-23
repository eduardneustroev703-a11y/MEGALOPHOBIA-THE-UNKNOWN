package com.megalophobia.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class StatueEntity extends PathfinderMob implements GeoEntity {
    private static final RawAnimation IDLE =
            RawAnimation.begin().thenLoop("animation.statue.idle");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public StatueEntity(EntityType<? extends StatueEntity> type, Level level) {
        super(type, level);
        this.xpReward = 80;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 500.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.FOLLOW_RANGE, 96.0D)
                .add(Attributes.ATTACK_DAMAGE, 24.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || tickCount % 2 != 0) return;

        Player nearest = level().getNearestPlayer(this, 96.0D);
        if (nearest == null) {
            getNavigation().stop();
            return;
        }

        Vec3 toStatue = position().add(0.0D, getBbHeight() * 0.5D, 0.0D)
                .subtract(nearest.getEyePosition()).normalize();
        boolean watched = nearest.hasLineOfSight(this)
                && nearest.getLookAngle().dot(toStatue) > 0.94D;

        if (watched) {
            getNavigation().stop();
            setDeltaMovement(Vec3.ZERO);
            setTarget(null);
        } else {
            getNavigation().moveTo(nearest, 1.25D);
            setTarget(nearest);
            if (distanceToSqr(nearest) < 5.0D && tickCount % 20 == 0) {
                nearest.hurt(damageSources().mobAttack(this), 24.0F);
            }
        }
    }

    @Override
    protected void registerGoals() {
        // Movement is controlled by the look-detection logic in tick().
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "idle", 5,
                state -> state.setAndContinue(IDLE)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
