package net.badlion.a;
import mc.*;


class pU implements Runnable {
   private final pT KP;
   pU(pT var1) {
      this.KP = var1;
   }

   @Override
   public void run() {
      pL.b(this.KP.KM).Rx().a(this.KP.KN.getUuid(), aHX.LEADER);
   }
}
