package net.badlion.a;
import mc.*;


class azT implements Runnable {
   private final azS cpr;
   azT(azS var1) {
      this.cpr = var1;
   }

   @Override
   public void run() {
      db.jE.reset();
   }
}
