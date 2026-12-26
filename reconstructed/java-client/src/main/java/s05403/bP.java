package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gc;

class bP implements net.badlion.clientcommon.util.cx<gc> {

   private final bF cdg;
   bP(bF var1) {
      this.cdg = var1;
   }

   public void update(gc var1) {
      this.cdg.textModeSettings.jO().setValue(var1);
   }
}
