package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sk implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   public void d(@Nullable Float var1) {
      int var2 = var1.intValue();
      if (var2 < 10) {
         db.minecraft.getGameSettings().el(true);
      } else {
         db.minecraft.getGameSettings().el(false);
         var2 = (int)(var2 / 10.0F) * 10;
         db.minecraft.getGameSettings().ds(var2);
      }
   }
}
