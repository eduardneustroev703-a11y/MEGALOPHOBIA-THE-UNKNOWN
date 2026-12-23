package com.megalophobia.client;

import net.minecraft.client.Minecraft;

/**
 * Client-only entry point invoked through DistExecutor from common block code.
 */
public final class ClientScreenOpener {
    private ClientScreenOpener() {
    }

    public static void openSurveillanceScreen() {
        Minecraft.getInstance().setScreen(new SurveillanceScreen());
    }
}
