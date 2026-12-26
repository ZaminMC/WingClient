package net.badlion.a;
import mc.*;
import mc.zx;


import com.google.common.base.Function;
import javax.annotation.Nullable;

class aOD implements Function<zx, Vg> {





   private final aOC cUo;
   aOD(aOC var1) {
      this.cUo = var1;
   }

   public Vg apply(@Nullable zx var1) {
      return var1 == null ? aOE.cUp : var1.getBadlionItemStack();
   }
}
