package net.badlion.a;
import mc.*;


class pZ implements At.a {
   private final pY Lc;
   pZ(pY var1) {
      this.Lc = var1;
   }

   @Override
   public void onClick() {
      this.Lc.close(true);
   }
}
