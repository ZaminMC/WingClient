package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class abM implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final abL aUY;
   abM(abL var1) {
      this.aUY = var1;
   }

   public void update(MutableBoolean var1) {
      db.getInstance().fc().invalidateAll();
   }
}
