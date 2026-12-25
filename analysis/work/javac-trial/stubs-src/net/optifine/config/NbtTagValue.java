package net.optifine.config;

public class NbtTagValue {
   private final String type;
   private final String value;
   public NbtTagValue(String type, String value) { this.type = type; this.value = value; }
   public String getType() { return this.type; }
   public String getValue() { return this.value; }

   public boolean matches(Object nbt) { return false; }
   public boolean matchesValue(String value) { return false; }

}
