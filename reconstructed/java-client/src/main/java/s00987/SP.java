package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class SP implements Ui<Float> {





   public void onChange(@Nullable Float var1) {
      db.minecraft.getGameSettings().du(var1.intValue());
   }
}
