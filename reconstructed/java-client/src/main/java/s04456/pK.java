package net.badlion.a;
import mc.*;


class pK implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final pJ KI;
   pK(pJ var1) {
      this.KI = var1;
   }

   public void av(String var1) {
      pJ.a(this.KI, var1);
      aBW var2 = pJ.d(this.KI).hx();
      if (var2 == aBW.OWN || var2 == aBW.ALL) {
         this.KI.vo();
      } else if (var2 == aBW.POCKETHOST) {
         pJ.e(this.KI).aK(var1);
      }
   }
}
