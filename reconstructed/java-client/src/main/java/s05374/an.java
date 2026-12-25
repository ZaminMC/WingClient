package net.badlion.clientcommon.mods.render;
import mc.*;


class an implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final Z cba;
   an(Z var1) {
      this.cba = var1;
   }

   public void av(String var1) {
      Z.c(this.cba, var1);
      Z.e(this.cba).update(null);
   }
}
