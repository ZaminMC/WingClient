package net.badlion.a;
import mc.*;


class Cn implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final Ck aax;
   Cn(Ck var1) {
      this.aax = var1;
   }

   public void b(Integer var1) {
      int var2 = 0;

      for (Ci var4 : (Iterable<Ci>) Ck.c(this.aax)) {
         var4.bv(var2 == var1);
         var2++;
      }
   }
}
