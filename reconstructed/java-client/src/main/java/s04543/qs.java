package net.badlion.a;
import mc.*;


class qs implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final qp Lt;
   qs(qp var1) {
      this.Lt = var1;
   }

   public void av(String var1) {
      qp.a(this.Lt, var1);
   }
}
