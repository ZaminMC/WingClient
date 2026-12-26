package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SL implements Ui<String> {





   private final Sf aJr;
   private final PP aJz;
   private final Wr aHJ;
   SL(Sf var1, PP var2, Wr var3) {
      this.aJr = var1;
      this.aJz = var2;
      this.aHJ = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aJz.d(this.aHJ);
   }
}
