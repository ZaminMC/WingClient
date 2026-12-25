package net.badlion.a;
import mc.*;


class Cb implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final BY aal;
   Cb(BY var1) {
      this.aal = var1;
   }

   public Boolean oX() {
      return this.aal.Cf.equals(this.aal.ZF.pX());
   }
}
