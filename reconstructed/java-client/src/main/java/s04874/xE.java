package net.badlion.a;
import mc.*;


class xE implements At.a {
   private final xB Sh;
   xE(xB var1) {
      this.Sh = var1;
   }

   @Override
   public void onClick() {
      this.Sh.close();
      xB.a(this.Sh).update(false);
   }
}
