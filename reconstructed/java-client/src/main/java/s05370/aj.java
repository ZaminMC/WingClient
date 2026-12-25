package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class aj implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final Z cba;
   aj(Z var1) {
      this.cba = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.isTrue()) {
         Z.a(this.cba, net.badlion.a.aui.HORIZONTAL);
      } else {
         Z.a(this.cba, net.badlion.a.aui.VERTICAL);
      }

      Z.e(this.cba).update(null);
   }
}
