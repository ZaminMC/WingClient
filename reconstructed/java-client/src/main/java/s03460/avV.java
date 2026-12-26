package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class avV implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final avQ cjs;
   avV(avQ var1) {
      this.cjs = var1;
   }

   public void update(MutableBoolean var1) {
      avQ.a(this.cjs, true);
      this.cjs.refreshSettingsPage();
   }
}
