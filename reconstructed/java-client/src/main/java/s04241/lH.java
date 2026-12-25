package net.badlion.a;
import mc.*;


class lH implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final lF DV;
   private final dF DU;
   lH(lF var1, dF var2) {
      this.DV = var1;
      this.DU = var2;
   }

   public Boolean oX() {
      return this.DU.getSnapFitting().getValue();
   }
}
