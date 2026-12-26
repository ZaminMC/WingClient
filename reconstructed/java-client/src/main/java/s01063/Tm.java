package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tm implements Ui<String> {





   private final Tl aJV;
   private final aNr aJQ;
   Tm(Tl var1, aNr var2) {
      this.aJV = var1;
      this.aJQ = var2;
   }

   public void onChange(@Nullable String var1) {
      if (this.aJQ != null) {
         new SZ(SZ.c(this.aJV.aJK), (Wr)SZ.d(this.aJV.aJK).get(), this.aJQ, SZ.a(this.aJV.aJK));
      }
   }
}
