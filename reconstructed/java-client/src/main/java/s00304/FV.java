package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class FV implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final FU agZ;
   private final Yq Gk;
   private final nc agj;
   FV(FU var1, Yq var2, nc var3) {
      this.agZ = var1;
      this.Gk = var2;
      this.agj = var3;
   }

   public void g(MutableBoolean var1) {
      this.Gk.setEnabled(var1.getValue());
      this.agj.sh();
   }
}
