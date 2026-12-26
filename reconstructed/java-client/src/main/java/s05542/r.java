package net.badlion.clientcommon.mods.render;
import mc.*;


class r implements net.badlion.clientcommon.util.cx<g.a> {



   private final o bZA;
   private final g.b bZz;
   r(o var1, g.b var2) {
      this.bZA = var1;
      this.bZz = var2;
   }

   public void update(g.a var1) {
      g.b.a(this.bZz, var1);
      this.bZA.bZw.refreshSettingsPage();
   }
}
