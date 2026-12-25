package net.badlion.a;
import mc.*;


class rg implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final qZ LV;
   rg(qZ var1) {
      this.LV = var1;
   }

   public void av(String var1) {
      this.LV.BX.aK(var1);
   }
}
