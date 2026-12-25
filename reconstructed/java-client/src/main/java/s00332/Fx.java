package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class Fx implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final Fu agg;
   Fx(Fu var1) {
      this.agg = var1;
   }

   public void g(MutableBoolean var1) {
      this.agg.GR.setEnabled(var1.getValue());
      if (this.agg.GV != null) {
         this.agg.GV.sh();
      }
   }
}
