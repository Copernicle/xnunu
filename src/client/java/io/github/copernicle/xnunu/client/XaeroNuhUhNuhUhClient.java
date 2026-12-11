package io.github.copernicle.xnunu.client;

import io.github.copernicle.xnunu.client.config.XaeroNuhUhNuhUhConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class XaeroNuhUhNuhUhClient implements ClientModInitializer {
    public static Logger LOGGER = LoggerFactory.getLogger("XaeroNuhUhNuhUh");

    @Override
    public void onInitializeClient() {
        LOGGER.info("XaeroNuhUhNuhUh Client Initialized");

        getConfig().load();

        ClientReceiveMessageEvents.ALLOW_GAME.register((message, overlay) -> filterMessage(message));
        ClientReceiveMessageEvents.ALLOW_CHAT.register((text, signedMessage, gameProfile, parameters, instant) -> this.filterMessage(text));
    }

    private boolean filterMessage(Component message) {
        if (!getConfig().enabled) return true;

        if (getConfig().filterMode == FilterMode.BLACKLIST) {
            for (String pattern : getConfig().blacklist) {
                if (message.getString().matches(pattern)) return false;
            }
        } else if (getConfig().filterMode == FilterMode.WHITELIST) {
            for (String pattern : getConfig().whitelist) {
                if (!message.getString().matches(pattern)) return false;
            }
        }

        return true;
    }

    public static XaeroNuhUhNuhUhConfig getConfig() {
        return XaeroNuhUhNuhUhConfig.INSTANCE;
    }
}
