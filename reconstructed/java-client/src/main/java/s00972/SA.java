package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SA implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   private final Sf aJr;
   SA(Sf var1) {
      this.aJr = var1;
   }

   public void d(@Nullable Float var1) {
      db.minecraft.Vg();
   }
}
