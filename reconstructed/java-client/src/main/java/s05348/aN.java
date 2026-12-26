package net.badlion.clientcommon.mods.render;
import mc.*;


import com.google.common.base.Function;

class aN implements Function<Boolean, Boolean> {

   private final aL cbB;
   aN(aL var1) {
      this.cbB = var1;
   }

   public Boolean apply(Boolean var1) {
      if (var1 && net.badlion.a.db.minecraft.US() == null) {
         aL var2 = this.cbB;
         aL.a(var2, aL.c(var2) ^ true);
      }

      return false;
   }
}
