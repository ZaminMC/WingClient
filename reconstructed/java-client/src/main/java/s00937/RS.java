package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class RS implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   private final RC aIN;
   RS(RC var1) {
      this.aIN = var1;
   }

   public void d(@Nullable Float var1) {
      db.minecraft.Vh();
   }
}
