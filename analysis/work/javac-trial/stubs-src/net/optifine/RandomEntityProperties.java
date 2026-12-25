package net.optifine;

import mc.jy;

public class RandomEntityProperties {
   public String name = null;
   public String basePath = null;
   public String[] resourceLocations = null;
   public String textureLocationBase = null;
   public Object[] textures = null;

   public RandomEntityProperties(String path, Object resourceLocations) {}
   public RandomEntityProperties(String path, Object resourceLocations, Object icons) {}
   public boolean isValid(String path) { return true; }
   public Object load(Object entity, Object resourceLocation, Object rand) { return null; }
   public mc.jy getTextureLocation(Object baseLocation, Object randomEntity) { return null; }
   public RandomEntityProperties(Object props, Object path, Object icons) {}
}
