package net.badlion.a;
import mc.*;


class mO implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final mN FZ;
   mO(mN var1) {
      this.FZ = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         mF.a(this.FZ.FX).bid().remove(this.FZ.FY);
         this.FZ.FX.rR();
      }
   }
}
