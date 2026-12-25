package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SL implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Sf aJr;
   private final PP aJz;
   private final Wr aHJ;
   SL(Sf var1, PP var2, Wr var3) {
      this.aJr = var1;
      this.aJz = var2;
      this.aHJ = var3;
   }

   public void dx(@Nullable String var1) {
      this.aJz.d(this.aHJ);
   }
}
