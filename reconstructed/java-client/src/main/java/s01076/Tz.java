package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Tz implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Tr aKk;
   private final Wr aHJ;
   Tz(Tr var1, Wr var2) {
      this.aKk = var1;
      this.aHJ = var2;
   }

   public void dx(@Nullable String var1) {
      Tr.a(this.aKk).d(this.aHJ);
   }
}
