package net.badlion.a;
import mc.*;
import mc.zx;


import com.google.common.base.Function;
import javax.annotation.Nullable;

class aOD implements Function<zx, Vg> {
   public Vg apply(zx var1) {
      return this.n(var1);
   }
   public Vg apply(Object var1) {
      return this.n((zx)var1);
   }

   private final aOC cUo;
   aOD(aOC var1) {
      this.cUo = var1;
   }

   public Vg n(@Nullable zx var1) {
      return var1 == null ? aOE.cUp : var1.getBadlionItemStack();
   }
}
