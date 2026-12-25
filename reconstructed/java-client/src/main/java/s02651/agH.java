package net.badlion.a;
import mc.*;


import org.joml.Vector3d;

class agH extends ahK<Vector3d> {
   public double E(Vector3d var1) {
      return this.d(var1);
   }
   public double E(Object var1) {
      return this.d((Vector3d)var1);
   }

   private final agF bee;
   agH(agF var1, ahL var2, boolean var3) {
      super(var2, var3);
      this.bee = var1;
   }

   public double d(Vector3d var1) {
      return var1.y;
   }

   public Vector3d a(Vector3d var1, double var2) {
      return new Vector3d(var1.x, var2, var1.z);
   }
}
