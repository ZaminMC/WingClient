package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class B implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final z caa;
   B(z var1) {
      this.caa = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && this.caa.isEnabled()) {
         z.bZX = 0;
         return true;
      } else {
         return false;
      }
   }
}
