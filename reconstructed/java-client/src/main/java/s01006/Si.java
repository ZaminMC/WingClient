package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Si implements Ui<Integer> {
   public void onChange(java.lang.Object var1) {
      this.j((Integer)(var1));
   }



   public void j(@Nullable Integer var1) {
      db.minecraft.getGameSettings().dC(var1);
      db.minecraft.Vg();
   }
}
