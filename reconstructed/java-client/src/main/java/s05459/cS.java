package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.WY;

class cS implements net.badlion.clientcommon.util.cx<WY> {
   public void update(WY var1) {
      this.P(var1);
   }
   public void update(Object var1) {
      this.P((WY)var1);
   }

   private final cN ceC;
   cS(cN var1) {
      this.ceC = var1;
   }

   public void P(WY var1) {
      cN.b(this.ceC, var1);
   }
}
