package net.badlion.a;
import mc.*;


class Ev implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final Et adG;
   private final aHj adH;
   Ev(Et var1, aHj var2) {
      this.adG = var1;
      this.adH = var2;
   }

   public Boolean oX() {
      return Et.a(this.adG) == this.adH;
   }
}
