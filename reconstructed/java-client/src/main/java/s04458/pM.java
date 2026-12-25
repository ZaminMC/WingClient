package net.badlion.a;
import mc.*;


class pM implements At.a {
   private final pL KM;
   pM(pL var1) {
      this.KM = var1;
   }

   @Override
   public void onClick() {
      this.KM.close();
   }
}
