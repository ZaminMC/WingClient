package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class st implements Function<Boolean, Boolean> {





   private final sr Nn;
   st(sr var1) {
      this.Nn = var1;
   }

   public Boolean apply(Boolean var1) {
      if (var1) {
         sr.a(this.Nn).value = false;

         for (Hk var3 : (Iterable<Hk>) sr.b(this.Nn)) {
            var3.ct(false);
         }
      }

      return true;
   }
}
