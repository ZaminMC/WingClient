package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class SO implements Um<Float> {





   public String format(@Nullable Float var1) {
      return PP.aGA.c(PP.aGA.translate("options.simulationDistance"), PP.aGA.translate("options.chunks", var1.intValue()));
   }
}
