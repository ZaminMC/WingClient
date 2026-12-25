package net.badlion.a;
import mc.*;


class xN implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final xM Sn;
   xN(xM var1) {
      this.Sn = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.Sn.Sj.yl();
      }
   }
}
