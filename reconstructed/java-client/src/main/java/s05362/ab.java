package net.badlion.clientcommon.mods.render;
import mc.*;


class ab implements net.badlion.clientcommon.util.cx<String> {

   private final Z cba;
   ab(Z var1) {
      this.cba = var1;
   }

   public void update(String var1) {
      Z.f(this.cba, var1);
      Z.e(this.cba).update(null);
   }
}
