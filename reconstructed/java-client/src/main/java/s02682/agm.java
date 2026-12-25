package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agm implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final agf bdG;
   agm(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      return var1 ? this.bdG.azY() : false;
   }
}
