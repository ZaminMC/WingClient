package net.badlion.a;
import mc.*;


class Lz implements Runnable {
   private final Ly arV;
   private final net.badlion.clientcommon.util.ag arU;
   Lz(Ly var1, net.badlion.clientcommon.util.ag var2) {
      this.arV = var1;
      this.arU = var2;
   }

   @Override
   public void run() {
      this.arV.a(this.arU);
   }
}
