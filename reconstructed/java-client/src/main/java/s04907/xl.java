package net.badlion.a;
import mc.*;


class xl implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final xa RV;
   xl(xa var1) {
      this.RV = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty()) {
         xa.a(this.RV, var1);
      }
   }
}
