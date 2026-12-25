package net.badlion.a;
import mc.*;


class xP implements At.a {
   private final xO So;
   xP(xO var1) {
      this.So = var1;
   }

   @Override
   public void onClick() {
      this.So.close(true);
   }
}
