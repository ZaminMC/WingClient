package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class auO implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final auK cig;
   private final auV cif;
   auO(auK var1, auV var2) {
      this.cig = var1;
      this.cif = var2;
   }

   public Boolean d(Boolean var1) {
      this.cif.getGraphicModeSettings().jg().setEnabled(var1);
      return var1;
   }
}
