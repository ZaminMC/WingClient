package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class auQ implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(java.lang.Object var1) {
      this.g((MutableBoolean)(var1));
   }



   private final auK cig;
   auQ(auK var1) {
      this.cig = var1;
   }

   public void g(MutableBoolean var1) {
      db.jn.clearCache();

      for (auV var3 : auG.c(this.cig.cie)) {
         var3.getGraphicModeSettings().jn().setValue(var1.getValue());
      }
   }
}
