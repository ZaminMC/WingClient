package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SH implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Sf aJr;
   SH(Sf var1) {
      this.aJr = var1;
   }

   public void dx(@Nullable String var1) {
      new Qw(this.aJr.aJo.get());
   }
}
