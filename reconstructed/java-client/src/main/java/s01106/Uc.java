package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Uc implements Um<Integer> {
   public String format(Integer var1) {
      return this.i(var1);
   }
   public String format(Object var1) {
      return this.i((Integer)var1);
   }

   public String i(@Nullable Integer var1) {
      switch (var1) {
         case 0:
            return PP.aGA.c(PP.aGA.translate("of.options.CHAT_BACKGROUND"), PP.aGA.translate("options.gamma.default"));
         case 1:
            return PP.aGA.c(PP.aGA.translate("of.options.CHAT_BACKGROUND"), PP.aGA.translate("of.general.compact"));
         case 2:
            return PP.aGA.c(PP.aGA.translate("of.options.CHAT_BACKGROUND"), PP.aGA.translate("options.off"));
         default:
            return PP.aGA.c(PP.aGA.translate("of.options.CHAT_BACKGROUND"), var1.toString());
      }
   }
}
