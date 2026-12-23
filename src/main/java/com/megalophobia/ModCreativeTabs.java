package com.megalophobia;

import com.megalophobia.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MegalophobiaMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.megalophobia.main"))
                    .icon(() -> ModItems.ANCIENT_RELIC.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.WATCHTOWER_BLUEPRINT.get());
                        output.accept(ModItems.SURVEILLANCE_COMPUTER.get());
                        output.accept(ModItems.FLASHLIGHT.get());
                        output.accept(ModItems.FLASHLIGHT_BATTERY.get());
                        output.accept(ModItems.ABYSSAL_SHARD.get());
                        output.accept(ModItems.GIANT_BONE.get());
                        output.accept(ModItems.LEVIATHAN_SCALE.get());
                        output.accept(ModItems.STATUE_FRAGMENT.get());
                        output.accept(ModItems.VOID_ESSENCE.get());
                        output.accept(ModItems.HUNTERS_JOURNAL.get());
                        output.accept(ModItems.WARDING_CHARM.get());
                        output.accept(ModItems.ANCIENT_RELIC.get());
                        output.accept(ModItems.GIANT_SPAWN_EGG.get());
                        output.accept(ModItems.LEVIATHAN_SPAWN_EGG.get());
                        output.accept(ModItems.STATUE_SPAWN_EGG.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
