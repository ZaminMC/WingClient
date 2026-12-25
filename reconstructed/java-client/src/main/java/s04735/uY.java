package net.badlion.a;
import mc.*;


import java.io.File;

class uY implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final uX Qb;
   uY(uX var1) {
      this.Qb = var1;
   }

   public void av(String var1) {
      File var2 = this.Qb.PZ.PK;
      if (!var1.isEmpty()) {
         File var3 = new File(var2, var1);
         if (!var3.exists()) {
            var3.mkdir();
         }
      }
   }
}
