package net.badlion.a;
import mc.*;


import java.util.Comparator;

class arM implements Comparator<UI> {
   public int compare(UI var1, UI var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((UI)var1, (UI)var2);
   }

   private final arL bUn;
   arM(arL var1) {
      this.bUn = var1;
   }

   public int a(UI var1, UI var2) {
      if (arL.a(this.bUn)) {
         UI var3 = var1;
         var1 = var2;
         var2 = var3;
      }

      if (var1.Xs() > var2.Xs()) {
         return 1;
      } else {
         return var2.Xs() > var1.Xs() ? -1 : 0;
      }
   }
}
