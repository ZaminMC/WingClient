package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tz implements Ui<String> {





   private final Tr aKk;
   private final Wr aHJ;
   Tz(Tr var1, Wr var2) {
      this.aKk = var1;
      this.aHJ = var2;
   }

   public void onChange(@Nullable String var1) {
      Tr.a(this.aKk).d(this.aHJ);
   }
}
