package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class yU implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final yQ UT;
   yU(yQ var1) {
      this.UT = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         yQ.UC = !yQ.UC;
      }

      return true;
   }
}
