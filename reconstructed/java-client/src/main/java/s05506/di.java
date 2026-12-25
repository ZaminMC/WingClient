package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;
import net.badlion.a.pm;

class di implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final dh cff;
   di(dh var1) {
      this.cff = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null && this.cff.isEnabled()) {
         net.badlion.a.db.getInstance().fI().k(pm.class);
         return true;
      } else {
         return false;
      }
   }
}
