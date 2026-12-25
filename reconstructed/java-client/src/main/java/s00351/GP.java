package net.badlion.a;
import mc.*;


class GP implements Runnable {
   private final GO aiz;
   GP(GO var1) {
      this.aiz = var1;
   }

   @Override
   public void run() {
      db.getInstance().fl().Rx().a(this.aiz.aiw, false);
   }
}
