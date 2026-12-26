package net.badlion.a;
import mc.*;


class wE implements net.badlion.clientcommon.util.cx<Boolean> {





   private final wD Rv;
   private final gm HN;
   wE(wD var1, gm var2) {
      this.Rv = var1;
      this.HN = var2;
   }

   public void update(Boolean var1) {
      if (var1) {
         this.HN.reset();
      }
   }
}
