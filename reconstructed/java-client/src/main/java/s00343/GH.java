package net.badlion.a;
import mc.*;


class GH implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final GE aiv;
   GH(GE var1) {
      this.aiv = var1;
   }

   public Boolean oX() {
      return GE.a(this.aiv) > 1;
   }
}
