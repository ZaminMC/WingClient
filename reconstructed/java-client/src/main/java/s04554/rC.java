package net.badlion.a;
import mc.*;


class rC implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final ry Ms;
   private final YB Md;
   rC(ry var1, YB var2) {
      this.Ms = var1;
      this.Md = var2;
   }

   public Boolean oX() {
      return ry.a(this.Ms) == this.Md;
   }
}
