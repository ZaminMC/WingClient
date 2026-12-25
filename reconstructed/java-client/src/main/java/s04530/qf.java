package net.badlion.a;
import mc.*;


class qf implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final pY Lc;
   qf(pY var1) {
      this.Lc = var1;
   }

   public void av(String var1) {
      pY.b(this.Lc, var1);
   }
}
