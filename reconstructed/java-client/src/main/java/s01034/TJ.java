package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class TJ implements Um<Float> {
   public String format(Float var1) {
      return this.b(var1);
   }
   public String format(Object var1) {
      return this.b((Float)var1);
   }

   public String b(@Nullable Float var1) {
      return PP.aGA.c(PP.aGA.translate("of.options.shaders.HAND_DEPTH_MUL"), var1 + "x");
   }
}
