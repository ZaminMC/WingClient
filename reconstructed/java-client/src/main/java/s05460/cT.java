package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.WY;

class cT implements net.badlion.clientcommon.util.cx<WY> {
   public void update(WY var1) {
      this.P(var1);
   }
   public void update(Object var1) {
      this.P((WY)var1);
   }

   private final cN ceC;
   cT(cN var1) {
      this.ceC = var1;
   }

   public void P(WY var1) {
      cN.c(this.ceC, var1);
   }
}
