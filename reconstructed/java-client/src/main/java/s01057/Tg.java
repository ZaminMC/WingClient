package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tg implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final SZ aJK;
   private final Wr aHJ;
   Tg(SZ var1, Wr var2) {
      this.aJK = var1;
      this.aHJ = var2;
   }

   public void dx(@Nullable String var1) {
      SZ.b(this.aJK).d(this.aHJ);
   }
}
