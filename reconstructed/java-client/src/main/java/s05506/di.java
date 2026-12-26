package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;
import net.badlion.a.pm;

class di implements Function<Boolean, Boolean> {

   private final dh cff;
   di(dh var1) {
      this.cff = var1;
   }

   public Boolean apply(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null && this.cff.isEnabled()) {
         net.badlion.a.db.getInstance().fI().k(pm.class);
         return true;
      } else {
         return false;
      }
   }
}
