package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

final class Xb implements Function<String, Xl> {
   public Xl apply(String var1) {
      return this.eF(var1);
   }
   public Xl apply(Object var1) {
      return this.eF((String)var1);
   }

   public Xl eF(String var1) {
      return WY.getComponentWithFormattingCodesFromParagraph(var1);
   }
}
