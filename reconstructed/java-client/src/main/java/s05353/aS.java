package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.aCN;

class aS implements net.badlion.clientcommon.util.cx<aCN> {
   public void update(aCN var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((aCN)var1);
   }

   private final aQ cbP;
   aS(aQ var1) {
      this.cbP = var1;
   }

   public void f(aCN var1) {
      if (this.cbP.beE()) {
         net.badlion.a.db.minecraft.Vg();
      }
   }
}
