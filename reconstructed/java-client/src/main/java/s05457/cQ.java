package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class cQ implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final cN ceC;
   cQ(cN var1) {
      this.ceC = var1;
   }

   public void update(MutableBoolean var1) {
      cN.a(this.ceC, var1.booleanValue());
   }
}
