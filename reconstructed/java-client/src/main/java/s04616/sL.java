package net.badlion.a;
import mc.*;


class sL implements At.a {
   private final sA NK;
   sL(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      for (He var2 : (Iterable<He>) sA.e(this.NK)) {
         var2.FB();
      }

      sA.f(this.NK);
   }
}
