package net.badlion.a;
import mc.*;


class qV implements At.a {
   private final qT LT;
   qV(qT var1) {
      this.LT = var1;
   }

   @Override
   public void onClick() {
      this.LT.at(true);
   }
}
