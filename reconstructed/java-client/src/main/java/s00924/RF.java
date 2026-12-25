package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RF implements Ui<Boolean> {
   public void onChange(Boolean var1) {
      this.q(var1);
   }
   public void onChange(Object var1) {
      this.q((Boolean)var1);
   }

   public void q(@Nullable Boolean var1) {
      db.getInstance().fK().k("ofBetterSnow", var1);
      aKN.update(var1);
      db.minecraft.Vg();
   }
}
