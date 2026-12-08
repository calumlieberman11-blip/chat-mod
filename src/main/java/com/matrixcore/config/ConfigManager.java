package com.matrixcore.config;

import com.google.gson.*;
import com.matrixcore.MatrixCore;
import com.matrixcore.module.Module;
import com.matrixcore.setting.Setting;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path root = FabricLoader.getInstance().getConfigDir().resolve("matrixcore");
    private final Path profiles = root.resolve("profiles");
    private final Path lastFile = root.resolve("last_profile.txt");
    private String current = "default";

    public String current() { return current; }
    private static String clean(String n) { return n.replaceAll("[^a-zA-Z0-9_-]", "_"); }

    public List<String> list() {
        try {
            Files.createDirectories(profiles);
            try (Stream<Path> s = Files.list(profiles)) {
                return s.map(p -> p.getFileName().toString())
                        .filter(n -> n.endsWith(".json"))
                        .map(n -> n.substring(0, n.length() - 5)).sorted().toList();
            }
        } catch (IOException e) { return List.of(); }
    }

    public void save(String name) {
        name = clean(name);
        JsonObject rootObj = new JsonObject();
        rootObj.addProperty("version", 1);
        JsonObject mods = new JsonObject();
        for (Module m : MatrixCore.MODULES.all()) {
            JsonObject o = new JsonObject();
            o.addProperty("enabled", m.isEnabled());
            o.addProperty("key", m.keybind);
            JsonObject st = new JsonObject();
            for (Setting<?> s : m.settings) st.add(s.name, s.save());
            o.add("settings", st);
            mods.add(m.name, o);
        }
        rootObj.add("modules", mods);
        try {
            Files.createDirectories(profiles);
            Path tmp = profiles.resolve(name + ".json.tmp");
            Files.writeString(tmp, GSON.toJson(rootObj));
            Files.move(tmp, profiles.resolve(name + ".json"), StandardCopyOption.REPLACE_EXISTING);
            Files.writeString(lastFile, name);
            current = name;
        } catch (IOException e) { e.printStackTrace(); }
    }

    public boolean load(String name) {
        name = clean(name);
        Path f = profiles.resolve(name + ".json");
        if (!Files.exists(f)) return false;
        try {
            JsonObject mods = JsonParser.parseString(Files.readString(f)).getAsJsonObject()
                    .getAsJsonObject("modules");
            for (Module m : MatrixCore.MODULES.all()) {
                if (!mods.has(m.name)) continue;
                JsonObject o = mods.getAsJsonObject(m.name);
                try {
                    if (o.has("key")) m.keybind = o.get("key").getAsInt();
                    if (o.has("settings")) {
                        JsonObject st = o.getAsJsonObject("settings");
                        for (Setting<?> s : m.settings) {
                            if (!st.has(s.name)) continue;
                            try { s.load(st.get(s.name)); }
                            catch (Exception ex) { s.reset(); }
                        }
                    }
                    if (o.has("enabled")) m.setEnabled(o.get("enabled").getAsBoolean());
                } catch (Exception ex) { ex.printStackTrace(); }
            }
            Files.writeString(lastFile, name);
            current = name;
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public void loadLast() {
        try { if (Files.exists(lastFile)) load(Files.readString(lastFile).trim()); } catch (IOException ignored) {}
    }

    public void delete(String name) {
        try { Files.deleteIfExists(profiles.resolve(clean(name) + ".json")); } catch (IOException ignored) {}
    }
}