package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class cF implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final cC cek;
   cF(cC var1) {
      this.cek = var1;
   }

   public void g(MutableBoolean var1) {
      cC.a(this.cek, var1.booleanValue());
   }
}
