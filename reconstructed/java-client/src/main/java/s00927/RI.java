package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RI implements Ui<Boolean> {
   public void onChange(Boolean var1) {
      this.q(var1);
   }
   public void onChange(Object var1) {
      this.q((Boolean)var1);
   }

   public void q(@Nullable Boolean var1) {
      db.getInstance().fK().k("ofNaturalTextures", var1);
      aMa.update(var1);
      aMa.clearCache();
      db.minecraft.Vg();
   }
}
