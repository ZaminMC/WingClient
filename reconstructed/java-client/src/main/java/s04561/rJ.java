package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class rJ implements Function<gc, String> {
   public String apply(gc var1) {
      return this.c(var1);
   }
   public String apply(Object var1) {
      return this.c((gc)var1);
   }

   private final rE Mv;
   rJ(rE var1) {
      this.Mv = var1;
   }

   public String c(gc var1) {
      return var1.getExampleString();
   }
}
