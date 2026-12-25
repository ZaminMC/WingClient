package net.optifine;

import mc.bmj;
import mc.boq;
import mc.jy;

public class CustomItemProperties {
   public String name = null;
   public String basePath = null;
   public int type = 0;
   public int[] items = null;
   public net.optifine.config.Range damage = null;
   public boolean damagePercent = false;
   public int damageMask = 0;
   public net.optifine.config.Range stackSize = null;
   public net.optifine.config.Range enchantmentIds = null;
   public net.optifine.config.Range enchantmentLevels = null;
   public String[] nbtNames = null;
   public int hand = 0;
   public int blend = 1;
   public int layer = 0;
   public int weight = 0;
   public net.optifine.config.NbtTagValue[] nbtTagValues = null;
   public int layerSpeed = 0;
   public int rotation = 0;
   public int speed = 0;
   public float scale = 1.0F;
   public mc.jy textureLocation = null;
   public java.util.Map mapTextureLocations = null;
   public Object[] models = null;
   public String[] pathsTexture = null;
   public Object customItems = null;
   public int customItemsId = -1;

   public CustomItemProperties(Object props, Object path) {}
   public boolean isValid(String path) { return true; }
   public void updateIcons(Object iconBuffer) {}
   public Object getSprite(Object item) { return null; }
   public String getTexture(LocationKind kind) { return null; }
   public static final int TYPE_ITEM = 0;
   public static final int TYPE_ENCHANTMENT = 1;
   public enum LocationKind { TEXTURE, MODEL }
   public void loadModels(Object modelBase) {}
   public void updateModelTexture(Object iconBuffer, Object itemModelGenerator) {}
   public void updateModelsFull() {}
   public static final int TYPE_ENCHANTMENT_2 = 2;
   public mc.boq getBakedModel(mc.jy variant, boolean fullModel) { return null; }
   public float getTextureWidth(mc.bmj icon) { return 0.0F; }
}
