package net.badlion.a;
import mc.*;


import java.util.concurrent.Callable;

class ac implements Callable<String> {
   private final Z el;
   ac(Z var1) {
      this.el = var1;
   }

   public String call() {
      return this.el.ei.k() + " frames";
   }
}
