package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SJ implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Sf aJr;
   SJ(Sf var1) {
      this.aJr = var1;
   }

   public void dx(@Nullable String var1) {
      new Qm(this.aJr.aJo.get());
   }
}
