package net.badlion.a;
import mc.*;


class Bw implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final Bv ZP;
   Bw(Bv var1) {
      this.ZP = var1;
   }

   public void f(Boolean var1) {
      this.ZP.ZN.update(var1);
   }
}
