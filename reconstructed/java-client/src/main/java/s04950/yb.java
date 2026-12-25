package net.badlion.a;
import mc.*;


class yb implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final ya Su;
   yb(ya var1) {
      this.Su = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.Su.St.yl();
      }
   }
}
