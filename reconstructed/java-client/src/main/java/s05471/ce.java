package net.badlion.clientcommon.mods.render;
import mc.*;


class ce implements net.badlion.clientcommon.util.cx<bY.a> {



   private final bY cdv;
   ce(bY var1) {
      this.cdv = var1;
   }

   public void update(bY.a var1) {
      bY.a(this.cdv, var1);
      this.cdv.refreshSettingsPage();
   }
}
