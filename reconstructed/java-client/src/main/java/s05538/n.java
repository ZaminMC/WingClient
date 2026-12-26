package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.aHf;

class n implements net.badlion.clientcommon.util.cx<aHf> {

   private final g bZw;
   n(g var1) {
      this.bZw = var1;
   }

   public void update(aHf var1) {
      if (var1 instanceof g.b) {
         g.b(this.bZw).remove(var1);
      }
   }
}
