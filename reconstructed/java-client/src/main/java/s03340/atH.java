package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class atH implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final atE cfo;
   atH(atE var1) {
      this.cfo = var1;
   }

   public void update(MutableBoolean var1) {
      if (var1.booleanValue()) {
         this.cfo.bgB();
      } else {
         atE.a(this.cfo, net.badlion.a.aui.VERTICAL);
         this.cfo.unlock();
      }
   }
}
