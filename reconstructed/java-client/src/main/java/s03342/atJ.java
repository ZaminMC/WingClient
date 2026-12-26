package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class atJ implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final atE cfo;
   atJ(atE var1) {
      this.cfo = var1;
   }

   public void update(MutableBoolean var1) {
      if (var1.isTrue()) {
         atE.b(this.cfo).jg().setEnabled(false);
      }
   }
}
