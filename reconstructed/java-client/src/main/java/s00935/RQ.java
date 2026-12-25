package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RQ implements Um<Float> {
   public String format(Float var1) {
      return this.b(var1);
   }
   public String format(Object var1) {
      return this.b((Float)var1);
   }

   public String b(@Nullable Float var1) {
      if (var1 == 0.0F) {
         return PP.aGA.c(PP.aGA.translate("options.fovEffectScale"), PP.aGA.translate("options.off"));
      } else {
         var1 = var1 / 100.0F;
         return PP.aGA.d(PP.aGA.translate("options.fovEffectScale"), Integer.toString((int)(var1 * var1 * 100.0F)));
      }
   }
}
