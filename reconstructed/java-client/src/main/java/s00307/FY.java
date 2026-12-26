package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class FY implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final FW ahb;
   private final nc agj;
   FY(FW var1, nc var2) {
      this.ahb = var1;
      this.agj = var2;
   }

   public void update(MutableBoolean var1) {
      this.ahb.GR.setEnabled(var1.getValue());
      if (this.agj != null) {
         this.agj.sh();
      }
   }
}
