package com.megalophobia.entity;

import com.megalophobia.MegalophobiaMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MegalophobiaMod.MOD_ID);

    public static final RegistryObject<EntityType<GiantEntity>> GIANT_OF_HORIZON =
            ENTITY_TYPES.register("giant_of_horizon",
                    () -> EntityType.Builder.of(GiantEntity::new, MobCategory.MONSTER)
                            .sized(12.5F, 64.0F)
                            .clientTrackingRange(32)
                            .updateInterval(3)
                            .build("giant_of_horizon"));

    public static final RegistryObject<EntityType<LeviathanEntity>> LEVIATHAN =
            ENTITY_TYPES.register("leviathan",
                    () -> EntityType.Builder.of(LeviathanEntity::new, MobCategory.WATER_CREATURE)
                            .sized(15.0F, 6.0F)
                            .clientTrackingRange(32)
                            .updateInterval(3)
                            .build("leviathan"));

    public static final RegistryObject<EntityType<StatueEntity>> STATUE =
            ENTITY_TYPES.register("statue",
                    () -> EntityType.Builder.of(StatueEntity::new, MobCategory.MONSTER)
                            .sized(1.2F, 2.8F)
                            .clientTrackingRange(16)
                            .updateInterval(2)
                            .build("statue"));

    private ModEntities() {}
}
