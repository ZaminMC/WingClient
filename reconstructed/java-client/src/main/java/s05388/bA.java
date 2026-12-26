package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class bA implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final bs ccz;
   bA(bs var1) {
      this.ccz = var1;
   }

   public void update(MutableBoolean var1) {
      net.badlion.a.db.jn.clearCache();
   }
}
