package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class tm implements Function<Boolean, Boolean> {





   private final sZ NY;
   tm(sZ var1) {
      this.NY = var1;
   }

   public Boolean apply(Boolean var1) {
      sZ.a(this.NY).azx().setValue(var1);
      return sZ.a(this.NY).azx().getValue();
   }
}
