package net.badlion.a;
import mc.*;


import java.util.List;

class vX implements Runnable {
   private final vP QB;
   private final List QD;
   vX(vP var1, List var2) {
      this.QB = var1;
      this.QD = var2;
   }

   @Override
   public void run() {
      for (vP.a var2 : (Iterable<vP.a>) this.QD) {
         if (!vP.a.b(var2) && vP.a.c(var2)) {
            vP.a.a(var2, awY.u(vP.a.a(var2)));
            vP.a.a(var2, false);
         }
      }
   }
}
