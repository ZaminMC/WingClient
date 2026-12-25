package net.badlion.a;
import mc.*;


class rk implements At.a {
   private final ri Mc;
   rk(ri var1) {
      this.Mc = var1;
   }

   @Override
   public void onClick() {
      this.Mc.close(true);
   }
}
