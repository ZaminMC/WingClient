package net.badlion.a;
import mc.*;


class xW implements At.a {
   private final xU St;
   xW(xU var1) {
      this.St = var1;
   }

   @Override
   public void onClick() {
      this.St.close(true);
   }
}
