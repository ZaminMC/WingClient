package net.badlion.a;
import mc.*;
import mc.wn;
import mc.adm;
import mc.cj;
import mc.akw;
import mc.ff;
import mc.ep;
import mc.ave;
import mc.ff;


public abstract class bb {
   protected final ave minecraft = ave.A();

   public abstract boolean a(wn var1, adm var2, cj var3, adm var4, cj var5);

   public final <T extends ep> boolean c(ff<T> var1) {
      bcy var2 = this.minecraft.u();
      if (var2 == null) {
         return false;
      } else {
         var2.a(var1);
         return true;
      }
   }
}
