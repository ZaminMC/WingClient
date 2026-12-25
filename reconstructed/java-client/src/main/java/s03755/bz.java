package net.badlion.a;
import mc.*;
import mc.adm;
import mc.ajv;
import mc.alz;
import mc.cj;
import mc.ns;
import mc.wn;


class bz implements bi {
   private final bk fI;
   bz(bk var1) {
      this.fI = var1;
   }

   @Override
   public boolean a(alz var1, wn var2, cj var3, adm var4) {
      int var5 = (Integer)var1.b(ajv.a);
      int var6 = ns.c((var2.y + 180.0) * 16.0 / 360.0 + 0.5) & 15;
      return var5 == var6;
   }
}
