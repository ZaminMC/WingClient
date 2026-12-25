package net.badlion.clientcommon.mods.render;
import mc.*;


class t implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final o bZA;
   private final g.b bZz;
   t(o var1, g.b var2) {
      this.bZA = var1;
      this.bZz = var2;
   }

   public void av(String var1) {
      g.b.a(this.bZz, var1.trim());
   }
}
