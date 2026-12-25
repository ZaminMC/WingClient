package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.aHf;

class i implements net.badlion.clientcommon.util.cx<aHf> {
   public void update(aHf var1) {
      this.c(var1);
   }
   public void update(Object var1) {
      this.c((aHf)var1);
   }

   private final g bZw;
   i(g var1) {
      this.bZw = var1;
   }

   public void c(aHf var1) {
      if (var1 instanceof g.c) {
         g.a(this.bZw).remove(var1);
      }
   }
}
