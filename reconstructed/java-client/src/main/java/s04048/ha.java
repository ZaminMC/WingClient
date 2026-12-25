package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class ha implements Function<Boolean, String> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.e((Boolean)(var1));
   }



   private final gQ Af;
   ha(gQ var1) {
      this.Af = var1;
   }

   public String e(Boolean var1) {
      return gQ.a(this.Af, var1);
   }
}
