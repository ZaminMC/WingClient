package net.badlion.a;
import mc.*;


class Cn implements net.badlion.clientcommon.util.cx<Integer> {





   private final Ck aax;
   Cn(Ck var1) {
      this.aax = var1;
   }

   public void update(Integer var1) {
      int var2 = 0;

      for (Ci var4 : (Iterable<Ci>) Ck.c(this.aax)) {
         var4.bv(var2 == var1);
         var2++;
      }
   }
}
