package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SI implements Ui<String> {





   private final Sf aJr;
   SI(Sf var1) {
      this.aJr = var1;
   }

   public void onChange(@Nullable String var1) {
      new Rq(this.aJr.aJo.get());
   }
}
