package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RZ implements Um<Float> {
   public String format(Float var1) {
      return this.b(var1);
   }
   public String format(Object var1) {
      return this.b((Float)var1);
   }

   public String b(@Nullable Float var1) {
      int var2 = var1.intValue();
      return var2 == 0
         ? PP.aGA.translate("options.off.composed", PP.aGA.translate("of.options.AF_LEVEL"))
         : PP.aGA.c(PP.aGA.translate("of.options.AF_LEVEL"), var2);
   }
}
