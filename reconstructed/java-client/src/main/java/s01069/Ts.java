package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Ts implements Um<Integer> {
   public java.lang.String format(java.lang.Object var1) {
      return this.i((Integer)(var1));
   }



   public String i(@Nullable Integer var1) {
      String var2 = var1 == 0 ? "OFF" : "FXAA " + var1 + "x";
      return PP.aGA.c(PP.aGA.translate("of.options.shaders.ANTIALIASING"), var2);
   }
}
