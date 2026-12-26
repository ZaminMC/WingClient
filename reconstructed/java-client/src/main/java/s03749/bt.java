package net.badlion.a;
import mc.*;
import mc.alz;
import mc.cq;
import mc.aiw;
import mc.cqNames;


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
         if ((var4 != aiwNames.D || var6.k() == cqNames.A) && (var4 != aiwNames.C || var6.k() == cqNames.B) && (var4 != aiwNames.E || var6.k() == cqNames.C)) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
