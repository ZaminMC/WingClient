package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class mU implements Function<Yv, String> {
   public String apply(Yv var1) {
      return this.e(var1);
   }
   public String apply(Object var1) {
      return this.e((Yv)var1);
   }

   private final mR Gd;
   mU(mR var1) {
      this.Gd = var1;
   }

   public String e(Yv var1) {
      return var1.getName();
   }
}
