package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class cj implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final ci cdE;
   cj(ci var1) {
      this.cdE = var1;
   }

   public void update(MutableBoolean var1) {
      net.badlion.a.db.jn.clearCache();
   }
}
