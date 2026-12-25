package net.badlion.a;
import mc.*;


class lR implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final lQ Ed;
   lR(lQ var1) {
      this.Ed = var1;
   }

   public void av(String var1) {
      lQ.a(this.Ed, var1);
   }
}
