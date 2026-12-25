package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class ago implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final agf bdG;
   ago(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      ahU var2 = db.getInstance().fC().wr().aBO();
      if (var2 != null) {
         var2.eZ(var1);
      }

      return var1;
   }
}
