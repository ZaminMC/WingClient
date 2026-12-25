package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sr implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   public void j(@Nullable Integer var1) {
      if (db.getInstance().fK().C("ofClouds", 0) == 0) {
         db.minecraft.getGameSettings().dy(var1 == 0 ? 1 : 2);
         db.minecraft.getGameSettings().aht();
      }

      db.minecraft.getGameSettings().dA(var1);
      db.minecraft.Vg();
   }
}
