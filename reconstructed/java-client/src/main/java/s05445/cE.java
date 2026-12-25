package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gp;

class cE implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final cC cek;
   cE(cC var1) {
      this.cek = var1;
   }

   public void av(String var1) {
      cC.a(this.cek, var1);
      cC.a(this.cek, new gp(var1));
   }
}
