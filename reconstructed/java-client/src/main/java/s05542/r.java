package net.badlion.clientcommon.mods.render;
import mc.*;


class r implements net.badlion.clientcommon.util.cx<g.a> {


   public void update(net.badlion.clientcommon.mods.render.g.a var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((net.badlion.clientcommon.mods.render.g.a)var1);
   }

   private final o bZA;
   private final g.b bZz;
   r(o var1, g.b var2) {
      this.bZA = var1;
      this.bZz = var2;
   }

   public void a(g.a var1) {
      g.b.a(this.bZz, var1);
      this.bZA.bZw.refreshSettingsPage();
   }
}
