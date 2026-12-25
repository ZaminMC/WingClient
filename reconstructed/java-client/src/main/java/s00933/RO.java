package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RO implements Ui<Float> {
   public void onChange(java.lang.Object var1) {
      this.d((Float)(var1));
   }



   public void d(@Nullable Float var1) {
      db.minecraft.getGameSettings().dE(var1.intValue());
   }
}
