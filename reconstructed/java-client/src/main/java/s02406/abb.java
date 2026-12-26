package net.badlion.a;
import mc.*;


class abb implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.b> {
   private final aaW aUA;

   abb(aaW var1) {
      this.aUA = var1;
   }

   public void update(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      this.d(var1);
   }

   public void d(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      aaW.e(this.aUA).setValue(aaW.a(this.aUA, var1));
   }
}
