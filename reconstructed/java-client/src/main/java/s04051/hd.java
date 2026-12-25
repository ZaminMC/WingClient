package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class hd implements Function<Boolean, String> {
   public String apply(Boolean var1) {
      return this.e(var1);
   }
   public String apply(Object var1) {
      return this.e((Boolean)var1);
   }

   private final gQ Af;
   hd(gQ var1) {
      this.Af = var1;
   }

   public String e(Boolean var1) {
      return gQ.a(this.Af, var1);
   }
}
