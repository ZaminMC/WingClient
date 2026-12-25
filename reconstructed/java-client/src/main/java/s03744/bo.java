package net.badlion.a;
import mc.*;
import mc.ajg;
import mc.alz;
import mc.cq;


import java.util.ArrayList;
import java.util.List;

class bo implements bh {
   private final bk fI;
   bo(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      cq.a var4 = (cq.a)var2.b(ajg.N);

      for (cq var6 : var1) {
         if (var4 == var6.k()) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
