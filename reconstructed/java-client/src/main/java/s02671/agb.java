package net.badlion.a;
import mc.*;


class agb implements Runnable {
   private final aga bdi;
   agb(aga var1) {
      this.bdi = var1;
   }

   @Override
   public void run() {
      synchronized (this.bdi.bcK) {
         aga.b(this.bdi);
      }
   }
}
