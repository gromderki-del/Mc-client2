package com.mkclient.module;

import com.google.gson.*;
import com.mkclient.MKClient;
import java.nio.file.*;
import net.fabricmc.loader.api.FabricLoader;

public class ConfigManager {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static Path file() { return FabricLoader.getInstance().getConfigDir().resolve("mkclient.json"); }

	public static void save() {
		try {
			JsonObject root = new JsonObject();
			for (ClientModule m : MKClient.modules.all) {
				JsonObject o = new JsonObject();
				o.addProperty("enabled", m.enabled);
				for (Setting s : m.settings) o.add(s.name, s.save());
				root.add(m.name, o);
			}
			Files.writeString(file(), GSON.toJson(root));
		} catch (Exception e) { e.printStackTrace(); }
	}

	public static void load() {
		try {
			if (!Files.exists(file())) return;
			JsonObject root = JsonParser.parseString(Files.readString(file())).getAsJsonObject();
			for (ClientModule m : MKClient.modules.all) {
				if (!root.has(m.name)) continue;
				JsonObject o = root.getAsJsonObject(m.name);
				if (o.has("enabled")) m.enabled = o.get("enabled").getAsBoolean();
				for (Setting s : m.settings) {
					try { if (o.has(s.name)) s.load(o.get(s.name)); } catch (Exception ignored) {}
				}
			}
		} catch (Exception e) { e.printStackTrace(); }
	}
}
