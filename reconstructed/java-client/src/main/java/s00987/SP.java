package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class SP implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().du(var1.intValue());
   }
}
