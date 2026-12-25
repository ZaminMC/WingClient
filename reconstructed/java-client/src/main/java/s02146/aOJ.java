package net.badlion.a;
import mc.*;
import mc.pf;


import com.google.common.base.Function;
import javax.annotation.Nullable;

final class aOJ implements Function<pf, Xy> {
   public Xy apply(pf var1) {
      return this.e(var1);
   }
   public Xy apply(Object var1) {
      return this.e((pf)var1);
   }

   @Nullable
   public Xy e(@Nullable pf var1) {
      return new aQA(var1);
   }
}
