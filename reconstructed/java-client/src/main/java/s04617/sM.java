package net.badlion.a;
import mc.*;


class sM implements At.a {
   private final sA NK;
   sM(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      for (He var2 : (Iterable<He>) sA.e(this.NK)) {
         var2.FA();
      }

      sA.f(this.NK);
   }
}
