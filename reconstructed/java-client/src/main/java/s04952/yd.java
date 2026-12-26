package net.badlion.a;
import mc.*;


class yd implements net.badlion.clientcommon.util.cx<Boolean> {





   private final yc SN;
   yd(yc var1) {
      this.SN = var1;
   }

   public void update(Boolean var1) {
      if (var1) {
         yc.a(this.SN).y(-10.0F, -10.0F);
      } else {
         yc.a(this.SN).y(0.0F, 0.0F);
      }
   }
}
