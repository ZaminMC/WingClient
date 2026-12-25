package net.badlion.a;
import mc.*;


class Cl implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final Ck aax;
   Cl(Ck var1) {
      this.aax = var1;
   }

   public void b(Integer var1) {
      Ck.a(this.aax, var1);
      Ck.a(this.aax);
   }
}
