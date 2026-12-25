package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class SO implements Um<Float> {
   public java.lang.String format(java.lang.Object var1) {
      return this.b((Float)(var1));
   }



   public String b(@Nullable Float var1) {
      return PP.aGA.c(PP.aGA.translate("options.simulationDistance"), PP.aGA.translate("options.chunks", var1.intValue()));
   }
}
