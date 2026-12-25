package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class To implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Tl aJV;
   private final aMT aJW;
   To(Tl var1, aMT var2) {
      this.aJV = var1;
      this.aJW = var2;
   }

   public void dx(@Nullable String var1) {
      this.aJW.ni(var1);
   }
}
