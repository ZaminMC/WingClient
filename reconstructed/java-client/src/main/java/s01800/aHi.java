package net.badlion.a;
import mc.*;


class aHi implements Runnable {
   private final aHh cAd;
   private final String cAc;
   aHi(aHh var1, String var2) {
      this.cAd = var1;
      this.cAc = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.cAc);
   }
}
