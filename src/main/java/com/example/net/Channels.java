package com.example.net;

import net.minecraft.resources.ResourceLocation;

public final class Channels {
    public static final String MODID = "modid";
    public static final ResourceLocation CLIENT_TO_SERVER_MESSAGE =
            ResourceLocation.fromNamespaceAndPath(MODID, "message");
    private Channels() {}
}
