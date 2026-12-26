package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class dl implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final dj cfk;
   dl(dj var1) {
      this.cfk = var1;
   }

   public void update(MutableBoolean var1) {
      net.badlion.a.db.jn.clearCache();
   }
}
