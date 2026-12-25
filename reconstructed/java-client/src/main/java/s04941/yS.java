package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class yS implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final yQ UT;
   private final Class UU;
   yS(yQ var1, Class var2) {
      this.UT = var1;
      this.UU = var2;
   }

   public Boolean d(Boolean var1) {
      return var1 ? this.UT.h(this.UU) : false;
   }
}
