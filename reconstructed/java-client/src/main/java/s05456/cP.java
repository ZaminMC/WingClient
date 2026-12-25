package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gp;

class cP implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final cN ceC;
   cP(cN var1) {
      this.ceC = var1;
   }

   public void av(String var1) {
      cN.a(this.ceC, var1);
      cN.a(this.ceC, new gp(var1));
   }
}
