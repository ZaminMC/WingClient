package net.badlion.a;
import mc.*;


class hU implements At.a {
   private final hS Av;
   hU(hS var1) {
      this.Av = var1;
   }

   @Override
   public void onClick() {
      this.Av.close();
      db.jg.cQ();
   }
}
