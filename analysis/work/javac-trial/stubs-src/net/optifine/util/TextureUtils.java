package net.optifine.util;

public class TextureUtils {
   public static int getGLMaximumTextureSize() { return 16384; }
   public static boolean isPowerOfTwo(int n) { return (n & (n - 1)) == 0; }
   public static Object scaleImage(Object image, Object area) { return image; }
   public static Object scaleToGrid(Object image, int gw, int gh) { return image; }
   public static int scaleToGrid(int size, int grid) { return size; }
   public static int scaleToMin(int size, int min) { return size; }
}
