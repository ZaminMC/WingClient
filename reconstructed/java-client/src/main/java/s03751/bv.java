package net.badlion.a;
import mc.*;
import mc.adm;
import mc.alz;
import mc.cj;
import mc.cq;
import mc.wn;


class bv implements bi {
   private final bk fI;
   bv(bk var1) {
      this.fI = var1;
   }

   @Override
   public boolean a(alz var1, wn var2, cj var3, adm var4) {
      cq var5 = bY.b(var1, "facing");
      return var5 == var2.aP().d();
   }
}
