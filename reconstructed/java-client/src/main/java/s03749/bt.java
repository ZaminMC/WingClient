package net.badlion.a;
import mc.*;
import mc.aiw;
import mc.alz;
import mc.cq;


import java.util.ArrayList;
import java.util.List;

class bt implements bh {
   private final bk fI;
   bt(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      aiw.a var4 = (aiw.a)var2.b(aiw.a);

      for (cq var6 : var1) {
         if ((var4 != aiw.a.d || var6.k() == mc.cqNames.A) && (var4 != aiw.a.c || var6.k() == mc.cqNames.B) && (var4 != aiw.a.e || var6.k() == mc.cqNames.C)) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
