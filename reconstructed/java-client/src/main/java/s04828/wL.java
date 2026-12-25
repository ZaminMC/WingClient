package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class wL implements Function<wF, String> {
   public String apply(wF var1) {
      return this.h(var1);
   }
   public String apply(Object var1) {
      return this.h((wF)var1);
   }

   private final wG Rx;
   wL(wG var1) {
      this.Rx = var1;
   }

   public String h(wF var1) {
      return var1.getName();
   }
}
