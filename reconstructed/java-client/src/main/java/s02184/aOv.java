package net.badlion.a;
import mc.*;
import mc.pf;


import com.google.common.base.Function;

final class aOv implements Function<pf, Xy> {
   public Xy apply(pf var1) {
      return this.e(var1);
   }
   public Xy apply(Object var1) {
      return this.e((pf)var1);
   }

   public Xy e(pf var1) {
      return new aQA(var1);
   }
}
