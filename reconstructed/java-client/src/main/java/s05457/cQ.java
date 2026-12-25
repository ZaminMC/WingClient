package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class cQ implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final cN ceC;
   cQ(cN var1) {
      this.ceC = var1;
   }

   public void g(MutableBoolean var1) {
      cN.a(this.ceC, var1.booleanValue());
   }
}
