package net.badlion.clientcommon.mods.render;
import mc.*;


class bd implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final bc cbV;
   bd(bc var1) {
      this.cbV = var1;
   }

   public void av(String var1) {
      bc.a(this.cbV, var1);
   }
}
