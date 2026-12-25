package net.badlion.a;
import mc.*;


class wA implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final wz Rp;
   wA(wz var1) {
      this.Rp = var1;
   }

   public void av(String var1) {
      if (var1.isEmpty()) {
         if (this.Rp.Rm) {
            this.Rp.xv();
         }
      } else {
         this.Rp.bw(var1);
      }
   }
}
