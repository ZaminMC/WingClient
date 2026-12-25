package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class SP implements Ui<Float> {
   public void onChange(java.lang.Object var1) {
      this.d((Float)(var1));
   }



   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().du(var1.intValue());
   }
}
