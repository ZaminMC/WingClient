package net.optifine.shaders;

public class Shaders {
   public static String shaderPackName = null;
   public static boolean canRenderQuads() { return true; }
   public static void enableTexture2D() {}
   public static void disableTexture2D() {}
   public static String getShaderPackName() { return shaderPackName; }
   public static boolean isDynamicHandLight() { return false; }
   public static boolean isMoon() { return false; }
   public static boolean isSun() { return false; }
   public static boolean isVignette() { return false; }
   public static void setShaderPack(String name) { shaderPackName = name; }
   public static void startup(Object minecraft) {}

   public static float aoLevel = -1.0F;
   public static boolean shaderPackLoaded = false;
   public static boolean isShadowPass = false;
   public static CloudSetting shaderPackClouds = CloudSetting.DEFAULT;

   public static class CloudSetting {
      public static final CloudSetting DEFAULT = new CloudSetting();
      public static final CloudSetting OFF = new CloudSetting();
      public static final CloudSetting FAST = new CloudSetting();
      public static final CloudSetting FANCY = new CloudSetting();
      public boolean isFancy() { return this == FANCY; }
      public boolean isOff() { return this == OFF; }
      public boolean isDefault() { return this == DEFAULT; }
   }

}
