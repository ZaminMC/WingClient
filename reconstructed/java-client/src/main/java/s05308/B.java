package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class B implements Function<Boolean, Boolean> {

   private final z caa;
   B(z var1) {
      this.caa = var1;
   }

   public Boolean apply(Boolean var1) {
      if (var1 && this.caa.isEnabled()) {
         z.bZX = 0;
         return true;
      } else {
         return false;
      }
   }
}
