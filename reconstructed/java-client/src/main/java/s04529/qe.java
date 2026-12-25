package net.badlion.a;
import mc.*;


class qe implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final pY Lc;
   qe(pY var1) {
      this.Lc = var1;
   }

   public void av(String var1) {
      pY.a(this.Lc, var1);
   }
}
