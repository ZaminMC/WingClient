package net.badlion.a;
import mc.*;


class kI implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final kB Dc;
   private final String De;
   kI(kB var1, String var2) {
      this.Dc = var1;
      this.De = var2;
   }

   public Boolean oX() {
      return kB.b(this.Dc).contains(this.De);
   }
}
