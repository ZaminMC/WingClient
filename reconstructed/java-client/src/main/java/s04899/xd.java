package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class xd implements Function<net.badlion.a.xo, String> {
   public String apply(xo var1) {
      return this.b(var1);
   }
   public String apply(Object var1) {
      return this.b((xo)var1);
   }

   private final xa RV;
   xd(xa var1) {
      this.RV = var1;
   }

   public String b(net.badlion.a.xo var1) {
      return var1.toString();
   }
}
