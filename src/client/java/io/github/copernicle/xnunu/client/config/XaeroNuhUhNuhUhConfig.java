package io.github.copernicle.xnunu.client.config;

import io.github.copernicle.xnunu.client.FilterMode;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import io.github.copernicle.xnunu.client.FilterMode;
import org.yaml.snakeyaml.DumperOptions;

public class XaeroNuhUhNuhUhConfig {
    public static final XaeroNuhUhNuhUhConfig INSTANCE = new XaeroNuhUhNuhUhConfig();

    public final Path configFile = FabricLoader.getInstance().getConfigDir().resolve("xnunu.yml");
    private final Yaml yaml = new Yaml();

    public boolean enabled = true;
    public FilterMode filterMode = FilterMode.BLACKLIST;
    public List<String> blacklist = new ArrayList<>();
    public List<String> whitelist = new ArrayList<>();

    public void save() {
        try {
            /* This one section was the biggest time sink. I don't really know YAML... It's probably cursed too. -Copernicle */
            DumperOptions options = new DumperOptions();
            options.setDefaultScalarStyle(DumperOptions.ScalarStyle.DOUBLE_QUOTED);
            Yaml yaml = new Yaml(options);
            Map<String, Object> data = new LinkedHashMap<>();

            data.put("enabled", enabled);
            data.put("filterMode", filterMode.name());
            data.put("blacklist", blacklist);
            data.put("blacklist", new String[] { "§f§a§i§r§x§a§e§r§o", "§n§o§m§i§n§i§m§a§p", "§x§a§e§r§o§w§m§n§e§t§h§e§r§i§s§f§a§i§r", "§r§e§s§e§t§x§a§e§r§o" });

            try (Writer writer = Files.newBufferedWriter(configFile)) {
                yaml.dump(data, writer);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load() {
        try {
            if (Files.notExists(configFile)) {
                save();
                return;
            }

            try (InputStream inputStream = Files.newInputStream(configFile)) {
                Map<String, Object> data = yaml.load(inputStream);
                if (data != null) {
                    enabled = (Boolean) data.getOrDefault("enabled", true);
                    filterMode = FilterMode.valueOf((String) data.getOrDefault("filterMode", "BLACKLIST"));
                    blacklist = (List<String>) data.getOrDefault("blacklist", new ArrayList<>());
                    whitelist = (List<String>) data.getOrDefault("whitelist", new ArrayList<>());
                }
            }
        } catch (IOException | ClassCastException e) {
            e.printStackTrace();
        }
    }
}
