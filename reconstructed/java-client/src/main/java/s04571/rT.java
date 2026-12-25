package net.badlion.a;
import mc.*;


class rT implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final rQ MH;
   private final rQ.a MI;
   rT(rQ var1, rQ.a var2) {
      this.MH = var1;
      this.MI = var2;
   }

   public Boolean oX() {
      return this.MI.equals(rQ.f(this.MH).get());
   }
}
