package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tm implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Tl aJV;
   private final aNr aJQ;
   Tm(Tl var1, aNr var2) {
      this.aJV = var1;
      this.aJQ = var2;
   }

   public void dx(@Nullable String var1) {
      if (this.aJQ != null) {
         new SZ(SZ.c(this.aJV.aJK), (Wr)SZ.d(this.aJV.aJK).get(), this.aJQ, SZ.a(this.aJV.aJK));
      }
   }
}
