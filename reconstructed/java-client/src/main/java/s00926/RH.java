package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RH implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   public void j(@Nullable Integer var1) {
      db.getInstance().fK().k("ofConnectedTextures", var1);
      db.jY.update(var1);
      db.minecraft.Vg();
      db.jY.clearCache();
      db.jY.bFv();
   }
}
