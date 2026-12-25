package net.badlion.a;
import mc.*;


class ub implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final ua OA;
   ub(ua var1) {
      this.OA = var1;
   }

   public void av(String var1) {
      ua.a(this.OA, var1);
   }
}
