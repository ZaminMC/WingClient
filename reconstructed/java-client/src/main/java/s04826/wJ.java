package net.badlion.a;
import mc.*;


class wJ implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final wG Rx;
   wJ(wG var1) {
      this.Rx = var1;
   }

   public void av(String var1) {
      if (var1.isEmpty()) {
         if (this.Rx.Rm) {
            this.Rx.xv();
            if (this.Rx.Rk == wF.NONE) {
               this.Rx.a(false, wF.NONE);
            }
         }
      } else {
         if (!this.Rx.Rm) {
            this.Rx.Rl = this.Rx.Rk;
            this.Rx.Rm = true;
            this.Rx.aA(true);
            this.Rx.Ew.n(this.Rx.xw());
         }

         this.Rx.Ew.aK(var1);
      }
   }
}
