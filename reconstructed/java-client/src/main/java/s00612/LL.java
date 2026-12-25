package net.badlion.a;
import mc.*;


class LL implements Runnable {
   private final LJ atq;
   private final String aqX;
   LL(LJ var1, String var2) {
      this.atq = var1;
      this.aqX = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
   }
}
