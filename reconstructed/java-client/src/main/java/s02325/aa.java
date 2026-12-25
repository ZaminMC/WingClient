package net.badlion.a;
import mc.*;


import java.util.concurrent.Callable;

class aa implements Callable<String> {
   private final Z el;
   aa(Z var1) {
      this.el = var1;
   }

   public String call() {
      return this.el.ei.i();
   }
}
