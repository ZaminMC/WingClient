package net.badlion.a;
import mc.*;


class kG implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final kB Dc;
   private final aFT Dd;
   kG(kB var1, aFT var2) {
      this.Dc = var1;
      this.Dd = var2;
   }

   public Boolean oX() {
      return kB.a(this.Dc).contains(this.Dd.name());
   }
}
