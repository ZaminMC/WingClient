package net.badlion.a;
import mc.*;


class acW implements Runnable {
   private final acT aWK;
   private final acK aWI;
   acW(acT var1, acK var2) {
      this.aWK = var1;
      this.aWI = var2;
   }

   @Override
   public void run() {
      this.aWI.logout();
   }
}
