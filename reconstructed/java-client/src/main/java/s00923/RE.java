package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RE implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   public void j(@Nullable Integer var1) {
      db.getInstance().fK().k("ofBetterGrass", var1);
      aKF.update(var1);
      aKF.clearCache();
      db.minecraft.Vg();
   }
}
