package net.badlion.clientcommon.mods.render;
import mc.*;


class cg implements net.badlion.clientcommon.util.cx<bY.a> {



   private final bY cdv;
   cg(bY var1) {
      this.cdv = var1;
   }

   public void update(bY.a var1) {
      bY.b(this.cdv, var1);
      this.cdv.refreshSettingsPage();
   }
}
