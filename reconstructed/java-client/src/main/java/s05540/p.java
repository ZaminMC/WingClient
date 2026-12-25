package net.badlion.clientcommon.mods.render;
import mc.*;


class p implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final o bZA;
   private final g.b bZz;
   p(o var1, g.b var2) {
      this.bZA = var1;
      this.bZz = var2;
   }

   public void av(String var1) {
      if (g.b.b(this.bZz).isTrue()) {
         this.bZz.bdl();
      }

      this.bZA.bZw.refreshSettingsPage();
   }
}
