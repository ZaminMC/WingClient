package net.badlion.clientcommon.mods.render;
import mc.*;


class ap implements net.badlion.clientcommon.util.cx<String> {

   private final Z cba;
   ap(Z var1) {
      this.cba = var1;
   }

   public void update(String var1) {
      Z.e(this.cba, var1);
      Z.e(this.cba).update(null);
   }
}
