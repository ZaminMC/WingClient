package net.badlion.a;
import mc.*;
import mc.zx;


import com.google.common.base.Function;
import javax.annotation.Nullable;
import org.jetbrains.annotations.NotNull;

final class aOR implements Function<zx, Vg> {
   public Vg apply(zx var1) {
      return this.n(var1);
   }
   public Vg apply(Object var1) {
      return this.n((zx)var1);
   }

   @NotNull
   public Vg n(@Nullable zx var1) {
      return var1 == null ? aOE.cUp : var1.getBadlionItemStack();
   }
}
