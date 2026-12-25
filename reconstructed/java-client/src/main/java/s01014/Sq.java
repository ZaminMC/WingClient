package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sq implements Um<Boolean> {
   public java.lang.String format(java.lang.Object var1) {
      return this.p((Boolean)(var1));
   }



   public String p(@Nullable Boolean var1) {
      return PP.aGA.c(PP.aGA.translate("options.entityShadows"), PP.aGA.translate("options." + (var1 ? "on" : "off")));
   }
}
