package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class G implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final D caj;
   G(D var1) {
      this.caj = var1;
   }

   public void update(MutableBoolean var1) {
      net.badlion.a.db.jn.clearCache();
   }
}
