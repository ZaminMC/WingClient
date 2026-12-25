package net.badlion.clientcommon.util;
import mc.*;


class e implements Runnable {
   private final net.badlion.clientcommon.util.b cCk;
   private final cx Cd;
   e(net.badlion.clientcommon.util.b var1, cx var2) {
      this.cCk = var1;
      this.Cd = var2;
   }

   @Override
   public void run() {
      this.cCk.S(this.Cd);
   }
}
