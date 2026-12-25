package net.badlion.a;
import mc.*;


class tP implements At.a {
   private final tO Op;
   tP(tO var1) {
      this.Op = var1;
   }

   @Override
   public void onClick() {
      this.Op.close();
   }
}
