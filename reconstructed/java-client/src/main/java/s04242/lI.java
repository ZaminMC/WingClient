package net.badlion.a;
import mc.*;


class lI implements At.a {
   private final lF DV;
   private final dF DU;
   lI(lF var1, dF var2) {
      this.DV = var1;
      this.DU = var2;
   }

   @Override
   public void onClick() {
      this.DU.getEditAlignment().setValue(!this.DU.getEditAlignment().booleanValue());
   }
}
