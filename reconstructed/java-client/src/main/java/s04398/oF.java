package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class oF implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final oE Ig;
   oF(oE var1) {
      this.Ig = var1;
   }

   public void g(MutableBoolean var1) {
      if (oE.a(this.Ig)) {
         oE.a(this.Ig, System.currentTimeMillis());
         db.minecraft.US().dp(50);
      }
   }
}
