package net.badlion.a;
import mc.*;


class BB implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final Bz ZY;
   BB(Bz var1) {
      this.ZY = var1;
   }

   public Boolean oX() {
      return this.ZY.Cf.equals(this.ZY.ZF.pX());
   }
}
