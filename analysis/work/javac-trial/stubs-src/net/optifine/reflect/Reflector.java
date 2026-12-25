package net.optifine.reflect;

public class Reflector {
   public static final ReflectorField Minecraft_defaultResourcePack = new ReflectorField();
   public static Object getFieldValue(ReflectorField field) { return field.getValue(); }
   public static Object getFieldValue(Object obj, ReflectorField field) { return field.getValue(); }
   public static int getFieldValueInt(ReflectorField field, int def) { return def; }
   public static void setFieldValueInt(ReflectorField field, int value) {}
   public static final ReflectorField EntityVillager_careerId = new ReflectorField();
   public static final ReflectorField EntityVillager_careerLevel = new ReflectorField();
   public static int getFieldValueInt(Object obj, ReflectorField field, int def) { return def; }
   public static void setFieldValueInt(Object obj, ReflectorField field, int value) {}
}
