package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rt implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Rq aIn;
   private final PP aHI;
   private final Wr aHJ;
   Rt(Rq var1, PP var2, Wr var3) {
      this.aIn = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHI.d(this.aHJ);
   }
}
