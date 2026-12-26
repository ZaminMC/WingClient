package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class ck implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final ci cdE;
   ck(ci var1) {
      this.cdE = var1;
   }

   public void update(MutableBoolean var1) {
      net.badlion.a.db.jn.clearCache();
   }
}
