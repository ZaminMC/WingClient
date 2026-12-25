package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class abX implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final abW aVU;
   abX(abW var1) {
      this.aVU = var1;
   }

   public Boolean d(Boolean var1) {
      if (abW.a(this.aVU).isTrue() && var1) {
         abW.a(this.aVU, !abW.b(this.aVU));
      } else if (abW.a(this.aVU).isFalse()) {
         abW.a(this.aVU, false);
      }

      return var1;
   }
}
