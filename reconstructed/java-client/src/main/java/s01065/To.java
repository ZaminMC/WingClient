package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class To implements Ui<String> {





   private final Tl aJV;
   private final aMT aJW;
   To(Tl var1, aMT var2) {
      this.aJV = var1;
      this.aJW = var2;
   }

   public void onChange(@Nullable String var1) {
      this.aJW.ni(var1);
   }
}
