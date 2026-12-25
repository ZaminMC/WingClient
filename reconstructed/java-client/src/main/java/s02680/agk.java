package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agk implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final agf bdG;
   agk(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         agf.c(this.bdG).setValue(!agf.c(this.bdG).getValue());
      }

      return var1;
   }
}
