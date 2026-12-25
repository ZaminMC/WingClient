package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RN implements Um<Float> {
   public java.lang.String format(java.lang.Object var1) {
      return this.b((Float)(var1));
   }



   public String b(@Nullable Float var1) {
      return var1 == 0.0F
         ? PP.aGA.c(PP.aGA.translate("options.screenEffectScale"), PP.aGA.translate("options.off"))
         : PP.aGA.d(PP.aGA.translate("options.screenEffectScale"), Integer.toString(var1.intValue()));
   }
}
