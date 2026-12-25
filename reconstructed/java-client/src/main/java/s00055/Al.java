package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class Al implements Function<VL, String> {
   public String apply(VL var1) {
      return this.c(var1);
   }
   public String apply(Object var1) {
      return this.c((VL)var1);
   }

   public String c(VL var1) {
      return var1.getUsername();
   }
}
