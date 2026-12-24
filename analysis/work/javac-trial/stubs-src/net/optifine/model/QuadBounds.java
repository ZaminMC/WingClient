package net.optifine.model;

public class QuadBounds {
   private float[] bounds = new float[6];
   public QuadBounds(Object quad) {}
   public float[] getBounds() { return this.bounds; }
   public float getMinX() { return this.bounds[0]; }
   public float getMinY() { return this.bounds[1]; }
   public float getMinZ() { return this.bounds[2]; }
   public float getMaxX() { return this.bounds[3]; }
   public float getMaxY() { return this.bounds[4]; }
   public float getMaxZ() { return this.bounds[5]; }
   public boolean isFaceQuad(Object face) { return false; }
   public boolean isFullQuad(Object face) { return false; }
}
