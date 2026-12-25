package net.badlion.a;
import mc.*;


class yd implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final yc SN;
   yd(yc var1) {
      this.SN = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         yc.a(this.SN).y(-10.0F, -10.0F);
      } else {
         yc.a(this.SN).y(0.0F, 0.0F);
      }
   }
}
