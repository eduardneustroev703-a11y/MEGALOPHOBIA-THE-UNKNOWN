package com.megalophobia.entity;

import com.megalophobia.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class GiantEntity extends PathfinderMob implements GeoEntity {

    private static final RawAnimation IDLE =
            RawAnimation.begin().thenLoop("animation.giant.idle");

    private static final RawAnimation WALK =
            RawAnimation.begin().thenLoop("animation.giant.walk");

    private final AnimatableInstanceCache cache =
            GeckoLibUtil.createInstanceCache(this);

    public GiantEntity(EntityType<? extends GiantEntity> type, Level level) {
        super(type, level);
        this.xpReward = 100;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 1000.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.08D)
                .add(Attributes.FOLLOW_RANGE, 256.0D)
                .add(Attributes.ATTACK_DAMAGE, 30.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && onGround() && tickCount % 35 == 0
                && getDeltaMovement().horizontalDistanceSqr() > 0.0004D) {
            placeFootprints();
        }
    }

    private void placeFootprints() {
        for (int side : new int[]{-1, 1}) {
            BlockPos print = BlockPos.containing(getX() + side * 3.2D, getY(), getZ() - 1.0D);
            if (level().isEmptyBlock(print) && level().getBlockState(print.below()).isSolid()) {
                level().setBlock(print, ModBlocks.GIANT_FOOTPRINT.get().defaultBlockState(), 3);
            }
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.25D, false));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.12D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 96.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(this, Player.class, true)
        );
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(
                this,
                "movement",
                5,
                state -> state.setAndContinue(state.isMoving() ? WALK : IDLE)
        ));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
