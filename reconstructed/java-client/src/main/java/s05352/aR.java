package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class aR implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final aQ cbP;
   aR(aQ var1) {
      this.cbP = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.getValue()) {
         this.cbP.H(230, 1, 180, 30);
      } else {
         this.cbP.H(230, 2, 180, 45);
      }
   }
}
