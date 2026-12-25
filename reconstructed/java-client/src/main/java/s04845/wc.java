package net.badlion.a;
import mc.*;


class wc implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final wb QK;
   wc(wb var1) {
      this.QK = var1;
   }

   public void av(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         vY.a(this.QK.QJ, var1);
      }
   }
}
