package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agj implements Function<Boolean, Boolean> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.d((Boolean)(var1));
   }



   private final agf bdG;
   agj(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         agf.b(this.bdG).setValue(!agf.b(this.bdG).getValue());
      }

      return var1;
   }
}
