package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class tG implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(java.lang.Object var1) {
      this.g((MutableBoolean)(var1));
   }



   private final tE Om;
   private final Yq Gk;
   tG(tE var1, Yq var2) {
      this.Om = var1;
      this.Gk = var2;
   }

   public void g(MutableBoolean var1) {
      this.Gk.setEnabled(var1.getValue());
   }
}
