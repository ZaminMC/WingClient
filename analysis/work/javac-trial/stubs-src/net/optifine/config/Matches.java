package net.optifine.config;

public class Matches {
   public static boolean block(int blockId, int metadata, String matchBlocks) { return false; }
   public static boolean block(int blockId, int metadata, int[] matchBlocks) { return false; }
   public static boolean block(int blockId, int metadata, Object[] matchBlocks) { return false; }
}
