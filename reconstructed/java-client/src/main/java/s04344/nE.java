package net.badlion.a;
import mc.*;


import java.util.ArrayList;

class nE implements Runnable {
   private final nB Hi;
   private final String Hj;
   nE(nB var1, String var2) {
      this.Hi = var1;
      this.Hj = var2;
   }

   @Override
   public void run() {
      ArrayList var1 = db.getInstance().fd().fJ(this.Hj);
      db.minecraft.q(new nF(this, var1));
   }
}
