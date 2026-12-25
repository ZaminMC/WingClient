package net.badlion.clientcommon.mods.render;
import mc.*;


class ce implements net.badlion.clientcommon.util.cx<bY.a> {


   public void update(net.badlion.clientcommon.mods.render.bY.a var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((net.badlion.clientcommon.mods.render.bY.a)var1);
   }

   private final bY cdv;
   ce(bY var1) {
      this.cdv = var1;
   }

   public void a(bY.a var1) {
      bY.a(this.cdv, var1);
      this.cdv.refreshSettingsPage();
   }
}
