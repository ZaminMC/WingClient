package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class auU implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final auG cie;
   auU(auG var1) {
      this.cie = var1;
   }

   public void g(MutableBoolean var1) {
      db.jn.clearCache();

      for (auV var3 : auG.e(this.cie)) {
         var3.getGraphicModeSettings().jq().setValue(var1.getValue());
      }
   }
}
