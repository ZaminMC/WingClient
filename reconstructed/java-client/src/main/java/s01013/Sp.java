package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sp implements Ui<Float> {





   public void onChange(@Nullable Float var1) {
      db.minecraft.getGameSettings().cs(var1 / 100.0F);
   }
}
