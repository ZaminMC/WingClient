package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agh implements Function<Boolean, Boolean> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.d((Boolean)(var1));
   }



   private final agf bdG;
   agh(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         db.getInstance().getWrapper().getActiveModProfile().getFullbright().toggle();
         db.minecraft.Va().adL();
      }

      return var1;
   }
}
