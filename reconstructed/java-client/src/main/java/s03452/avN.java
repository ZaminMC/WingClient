package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class avN implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final avM ciS;
   avN(avM var1) {
      this.ciS = var1;
   }

   public Boolean d(Boolean var1) {
      return var1 && db.minecraft.US() == null ? avM.a(this.ciS) : false;
   }
}
