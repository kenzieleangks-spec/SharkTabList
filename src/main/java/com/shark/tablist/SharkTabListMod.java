package com.shark.tablist;

import net.fabricmc.api.ClientModInitializer;

public class SharkTabListMod implements ClientModInitializer {
    public static boolean enabled = true;
    public static float scale = 0.65f;

    @Override
    public void onInitializeClient() {
        System.out.println("[SharkTabList] Loaded!");
    }
}
