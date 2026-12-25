package net.badlion.a;
import mc.*;


class Dp implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final Do acF;
   Dp(Do var1) {
      this.acF = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         Dm.a(this.acF.acE).yl();
      }
   }
}
