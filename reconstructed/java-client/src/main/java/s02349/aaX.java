package net.badlion.a;
import mc.*;


class aaX implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.b> {   public void update(aaW var1) {
      this.d((b)var1);
   }




   public void update(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      this.d(var1);
   }
   private final aaW aUA;
   aaX(net.badlion.a.aaW.b var1) {
      this.aUA = var1;
   }

   public void d(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      aaW.a(this.aUA).setValue(aaW.a(this.aUA, var1));
   }
}
