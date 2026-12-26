package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Sn implements Ui<Integer> {





   public void onChange(@Nullable Integer var1) {
      db.minecraft.getGameSettings().dD(var1);
   }
}
