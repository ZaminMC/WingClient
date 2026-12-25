package net.badlion.a;
import mc.*;


class vp implements Runnable {
   private final uT PZ;
   vp(uT var1) {
      this.PZ = var1;
   }

   @Override
   public void run() {
      uT.g(this.PZ);
      this.PZ.xf();
      uT.h(this.PZ);
   }
}
