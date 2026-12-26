package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rt implements Ui<String> {





   private final Rq aIn;
   private final PP aHI;
   private final Wr aHJ;
   Rt(Rq var1, PP var2, Wr var3) {
      this.aIn = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aHI.d(this.aHJ);
   }
}
