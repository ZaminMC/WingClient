package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SC implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   private final Sf aJr;
   private final Runnable aJt;
   SC(Sf var1, Runnable var2) {
      this.aJr = var1;
      this.aJt = var2;
   }

   public void j(@Nullable Integer var1) {
      db.minecraft.getGameSettings().dw(var1);
      db.jp.b(this.aJt, 1L);
   }
}
