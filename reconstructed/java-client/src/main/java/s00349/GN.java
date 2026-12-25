package net.badlion.a;
import mc.*;


class GN implements Runnable {
   private final GM aiy;
   GN(GM var1) {
      this.aiy = var1;
   }

   @Override
   public void run() {
      db.getInstance().fl().Rx().a(this.aiy.aiw, true);
   }
}
