package net.badlion.a;
import mc.*;


class Ie implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final Id akn;
   Ie(Id var1) {
      this.akn = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.akn.akh.a(this.akn.akf, true);
      }
   }
}
