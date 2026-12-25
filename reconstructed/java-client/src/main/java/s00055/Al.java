package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class Al implements Function<VL, String> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.c((VL)(var1));
   }



   public String c(VL var1) {
      return var1.getUsername();
   }
}
