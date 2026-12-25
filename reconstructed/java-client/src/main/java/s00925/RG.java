package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RG implements Ui<Boolean> {
   public void onChange(Boolean var1) {
      this.q(var1);
   }
   public void onChange(Object var1) {
      this.q((Boolean)var1);
   }

   public void q(@Nullable Boolean var1) {
      db.getInstance().fK().k("ofCustomColors", var1);
      db.jU.update(false);
      db.minecraft.Vg();
   }
}
