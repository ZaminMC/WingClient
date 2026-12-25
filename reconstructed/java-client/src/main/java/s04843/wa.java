package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class wa implements Function<awJ, String> {
   public String apply(awJ var1) {
      return this.b(var1);
   }
   public String apply(Object var1) {
      return this.b((awJ)var1);
   }

   private final vY QJ;
   wa(vY var1) {
      this.QJ = var1;
   }

   public String b(awJ var1) {
      return var1.label;
   }
}
