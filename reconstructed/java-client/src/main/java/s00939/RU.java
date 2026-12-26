package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class RU implements Ui<String> {





   private final RC aIN;
   private final PP aHI;
   private final Wr aHJ;
   RU(RC var1, PP var2, Wr var3) {
      this.aIN = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aHI.d(this.aHJ);
   }
}
