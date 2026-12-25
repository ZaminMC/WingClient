package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Qu implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Qm aHE;
   private final PP aHI;
   private final Wr aHJ;
   Qu(Qm var1, PP var2, Wr var3) {
      this.aHE = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHI.d(this.aHJ);
   }
}
