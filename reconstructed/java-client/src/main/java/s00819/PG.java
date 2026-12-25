package net.badlion.a;
import mc.*;


class PG implements Runnable {
   private final PF aGj;
   PG(PF var1) {
      this.aGj = var1;
   }

   @Override
   public void run() {
      PF.a(this.aGj);
   }
}
