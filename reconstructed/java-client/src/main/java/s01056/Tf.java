package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tf implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final SZ aJK;
   private final aMQ aJJ;
   private final Wr aHJ;
   private final aNr aJQ;
   Tf(SZ var1, aMQ var2, Wr var3, aNr var4) {
      this.aJK = var1;
      this.aJJ = var2;
      this.aHJ = var3;
      this.aJQ = var4;
   }

   public void dx(@Nullable String var1) {
      this.aJJ.bGH();
      db.minecraft.k(null);
      new SZ(this.aJJ, this.aHJ, this.aJQ, SZ.a(this.aJK));
   }
}
