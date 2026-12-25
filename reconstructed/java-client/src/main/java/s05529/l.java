package net.badlion.clientcommon.mods.render;
import mc.*;


class l implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final j bZy;
   private final g.c bZx;
   l(j var1, g.c var2) {
      this.bZy = var1;
      this.bZx = var2;
   }

   public void av(String var1) {
      g.c.b(this.bZx, var1);
   }
}
