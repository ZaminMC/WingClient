package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class st implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final sr Nn;
   st(sr var1) {
      this.Nn = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         sr.a(this.Nn).value = false;

         for (Hk var3 : (Iterable<Hk>) sr.b(this.Nn)) {
            var3.ct(false);
         }
      }

      return true;
   }
}
