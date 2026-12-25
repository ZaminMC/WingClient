package net.badlion.a;
import mc.*;


class acM implements Runnable {
   private final acK aWB;
   acM(acK var1) {
      this.aWB = var1;
   }

   @Override
   public void run() {
      acK.a(this.aWB);
   }
}
