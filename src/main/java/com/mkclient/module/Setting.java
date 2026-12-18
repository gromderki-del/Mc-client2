package com.mkclient.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;

public abstract class Setting {
	public final String name;
	protected Setting(String name) { this.name = name; }
	public abstract JsonElement save();
	public abstract void load(JsonElement e);

	public static class Bool extends Setting {
		public boolean value;
		public Bool(String n, boolean def) { super(n); value = def; }
		public JsonElement save() { return new JsonPrimitive(value); }
		public void load(JsonElement e) { value = e.getAsBoolean(); }
	}

	public static class Num extends Setting {
		public double value, min, max, step;
		public Num(String n, double def, double min, double max, double step) {
			super(n); this.min = min; this.max = max; this.step = step; this.value = def;
		}
		public void set(double v) {
			v = Math.round(v / step) * step;
			value = Math.max(min, Math.min(max, v));
		}
		public void setFraction(double f) { set(min + (max - min) * Math.max(0, Math.min(1, f))); }
		public double fraction() { return (value - min) / (max - min); }
		public int i() { return (int) Math.round(value); }
		public String display() {
			return step >= 1 ? String.valueOf((int) Math.round(value)) : String.format(Locale.ROOT, "%.1f", value);
		}
		public JsonElement save() { return new JsonPrimitive(value); }
		public void load(JsonElement e) { set(e.getAsDouble()); }
	}

	public static class Mode extends Setting {
		public final String[] modes;
		public int index;
		public Mode(String n, int def, String... modes) { super(n); this.modes = modes; this.index = def; }
		public String get() { return modes[index]; }
		public void next() { index = (index + 1) % modes.length; }
		public JsonElement save() { return new JsonPrimitive(index); }
		public void load(JsonElement e) { index = Math.floorMod(e.getAsInt(), modes.length); }
	}

	public static class Color extends Setting {
		public static final int[] PALETTE = {
				0x8B5CF6, 0x3B82F6, 0x22D3EE, 0x10B981, 0xFACC15, 0xF97316, 0xEF4444, 0xFFFFFF, 0x000000 };
		public int rgb;
		public Color(String n, int def) { super(n); rgb = def; }
		public JsonElement save() { return new JsonPrimitive(rgb); }
		public void load(JsonElement e) { rgb = e.getAsInt() & 0xFFFFFF; }
	}
}
