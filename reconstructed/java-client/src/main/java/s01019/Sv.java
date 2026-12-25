package net.badlion.a;
import mc.*;


class Sv implements Runnable {
   private final Su aJq;
   Sv(Su var1) {
      this.aJq = var1;
   }

   @Override
   public void run() {
      db.minecraft.Vg();
   }
}
