package net.badlion.a;
import mc.*;
import mc.zw;


import com.google.common.base.Function;
import javax.annotation.Nullable;

class aON implements Function<zw, Ve> {
   public Ve apply(zw var1) {
      return this.d(var1);
   }
   public Ve apply(Object var1) {
      return this.d((zw)var1);
   }

   private final aOM cUx;
   aON(aOM var1) {
      this.cUx = var1;
   }

   public Ve d(@Nullable zw var1) {
      return new aOI(var1);
   }
}
