package net.badlion.a;
import mc.*;
import mc.amo;


import com.google.common.base.Function;
import javax.annotation.Nullable;

final class cH implements Function<amo, Iterable<Comparable>> {
   public Iterable apply(amo var1) {
      return this.c(var1);
   }
   public Iterable apply(Object var1) {
      return this.c((amo)var1);
   }

   @Nullable
   public Iterable<Comparable> c(@Nullable amo var1) {
      return var1.c();
   }
}
