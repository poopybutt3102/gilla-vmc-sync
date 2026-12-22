package com.gilla.vmcsync;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.Text;

import java.util.Locale;

public class GillaVmcSyncClient implements ClientModInitializer {
    private static int lastSpeed = -1;

    @Override
    public void onInitializeClient() {
    }

    public static void handleTitle(Text title) {
        if (title == null) {
            return;
        }
        String upper = title.getString().toUpperCase(Locale.ROOT);
        if (upper.contains("YOU ARE THE MONSTER") || upper.contains("SANDBOX MODE")) {
            applySpeed(15);
        } else if (upper.contains("SURVIVE") || upper.contains("GILLA LOBBY") || upper.contains("MONSTER WINS")) {
            applySpeed(10);
        }
    }

    private static void applySpeed(int speed) {
        if (lastSpeed == speed) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) {
            return;
        }
        ClientPlayNetworkHandler handler = client.getNetworkHandler();
        if (handler == null) {
            return;
        }
        lastSpeed = speed;
        handler.sendChatCommand("vmc set gtMaxJumpSpeed " + speed);
    }
}
