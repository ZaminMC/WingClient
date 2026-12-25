package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class dd implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final db ceO;
   dd(db var1) {
      this.ceO = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null) {
         db.a(this.ceO).setValue(!db.a(this.ceO).getValue());
         return true;
      } else {
         return false;
      }
   }
}
