package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tg implements Ui<String> {





   private final SZ aJK;
   private final Wr aHJ;
   Tg(SZ var1, Wr var2) {
      this.aJK = var1;
      this.aHJ = var2;
   }

   public void onChange(@Nullable String var1) {
      SZ.b(this.aJK).d(this.aHJ);
   }
}
