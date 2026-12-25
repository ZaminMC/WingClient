package net.badlion.a;
import mc.*;


class ux implements At.a {
   private final uw Pp;
   ux(uw var1) {
      this.Pp = var1;
   }

   @Override
   public void onClick() {
      this.Pp.close(true);
   }
}
