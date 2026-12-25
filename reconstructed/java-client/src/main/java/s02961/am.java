package net.badlion.a;
import mc.*;
import mc.cx;
import mc.jy;
import mc.zw;


import java.util.concurrent.Phaser;

final class am implements Runnable {
   private final bot et;
   private final zw eB;
   private final Phaser ek;
   am(bot var1, zw var2, Phaser var3) {
      this.et = var1;
      this.eB = var2;
      this.ek = var3;
   }

   @Override
   public void run() {
      try {
         for (String var2 : this.et.a(this.eB)) {
            jy var3 = this.et.a(var2);
            if (this.et.s.put(var2, var3) == null) {
               try {
                  bgl var4 = this.et.c(var3);
                  this.et.h.put(var3, var4);
               } catch (Exception var8) {
                  ad.access$000().warn("Unable to load item model: '" + var3 + "' for item: '" + zw.e.c(this.eB) + "'", var8);
               }
            }
         }
      } finally {
         this.ek.arriveAndDeregister();
      }
   }
}
