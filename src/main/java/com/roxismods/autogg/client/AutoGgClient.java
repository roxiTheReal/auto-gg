package com.roxismods.autogg.client;


import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.AutoConfig.*;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import com.roxismods.autogg.AutoGgConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public class AutoGgClient implements ClientModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger("autogg");

    private static KeyBinding ggKey;
    private static KeyBinding glKey;
    private static KeyBinding sillyKey;

    @Override
    public void onInitializeClient() {
        AutoConfig.register(AutoGgConfig.class, JanksonConfigSerializer::new);
        AutoGgConfig cfg = AutoConfig.getConfigHolder(AutoGgConfig.class).getConfig();
        if (cfg.ggMessages.isEmpty()) {
            cfg.ggMessages.add("gg");
        }
        if (cfg.glMessages.isEmpty()) {
            cfg.glMessages.add("gl");
        }
        if (cfg.sillyMessages.isEmpty()) {
            cfg.sillyMessages.add(":3");
        }
        ggKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.autogg.gg",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_BRACKET,
                "category.autogg"
        ));

        glKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.autogg.gl",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_BRACKET,
                "category.autogg"
        ));

        sillyKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.autogg.silly",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_BACKSLASH,
                "category.autogg"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (ggKey.wasPressed()) sendAutoMessage(client, "gg");
            while (glKey.wasPressed()) sendAutoMessage(client, "gl");
            while (sillyKey.wasPressed()) sendAutoMessage(client, ":3");
        });

        LOGGER.info("Auto GG/GL/:3 has been initialized! :3");
    }

    private static final Random RANDOM = new Random();

    private static void sendAutoMessage(MinecraftClient client, String type) {
        if (client.player == null || client.getNetworkHandler() == null) return;

        AutoGgConfig cfg = AutoConfig.getConfigHolder(AutoGgConfig.class).getConfig();
        List<String> messages;

        switch (type) {
            case "gg" -> messages = cfg.ggMessages;
            case "gl" -> messages = cfg.glMessages;
            case ":3" -> messages = cfg.sillyMessages;
            default -> { return; }
        }

        if (messages.isEmpty()) return;

        String message = messages.get(RANDOM.nextInt(messages.size()));

        if (cfg.uppercase) {
            message = message.toUpperCase();
        }

        if (!cfg.suffix.isBlank()) {
            message += cfg.suffix;
        }

        client.getNetworkHandler().sendChatMessage(message);
    }
}
