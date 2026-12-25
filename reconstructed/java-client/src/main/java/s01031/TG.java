package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class TG implements Um<Boolean> {
   public String format(Boolean var1) {
      return this.p(var1);
   }
   public String format(Object var1) {
      return this.p((Boolean)var1);
   }

   public String p(@Nullable Boolean var1) {
      return PP.aGA.c(PP.aGA.translate("of.options.shaders.SPECULAR_MAP"), PP.aGA.translate("options." + (var1 ? "on" : "off")));
   }
}
