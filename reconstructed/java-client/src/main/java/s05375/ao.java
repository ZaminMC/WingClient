package net.badlion.clientcommon.mods.render;
import mc.*;


class ao implements net.badlion.clientcommon.util.cx<String> {

   private final Z cba;
   ao(Z var1) {
      this.cba = var1;
   }

   public void update(String var1) {
      Z.d(this.cba, var1);
      Z.e(this.cba).update(null);
   }
}
