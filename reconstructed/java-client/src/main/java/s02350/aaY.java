package net.badlion.a;
import mc.*;


class aaY implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.b> {



   public void update(b var1) {
      this.d(var1);
   }
   public void update(Object var1) {
      this.d((b)var1);
   }

   private final aaW aUA;
   aaY(aaW var1) {
      this.aUA = var1;
   }

   public void d(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      aaW.b(this.aUA).setValue(aaW.a(this.aUA, var1));
   }
}
