package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sm implements Um<Integer> {
   public java.lang.String format(java.lang.Object var1) {
      return this.i((Integer)(var1));
   }



   public String i(@Nullable Integer var1) {
      switch (var1) {
         case 0:
            return PP.aGA.c(PP.aGA.translate("options.attackIndicator"), PP.aGA.translate("options.off"));
         case 1:
            return PP.aGA.c(PP.aGA.translate("options.attackIndicator"), PP.aGA.translate("options.attack.crosshair"));
         case 2:
            return PP.aGA.c(PP.aGA.translate("options.attackIndicator"), PP.aGA.translate("options.attack.hotbar"));
         default:
            return PP.aGA.c(var1.toString());
      }
   }
}
