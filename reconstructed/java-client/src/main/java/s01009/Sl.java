package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sl implements Um<Integer> {
   public java.lang.String format(java.lang.Object var1) {
      return this.i((Integer)(var1));
   }



   public String i(@Nullable Integer var1) {
      String var2 = var1 == 0 ? PP.aGA.translate("options.guiScale.auto") : var1.toString();
      return PP.aGA.c(PP.aGA.translate("options.guiScale"), var2);
   }
}
