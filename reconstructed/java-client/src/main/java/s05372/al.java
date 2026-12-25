package net.badlion.clientcommon.mods.render;
import mc.*;


class al implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final Z cba;
   al(Z var1) {
      this.cba = var1;
   }

   public void av(String var1) {
      Z.a(this.cba, var1);
      Z.e(this.cba).update(null);
   }
}
