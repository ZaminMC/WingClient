package net.badlion.a;
import mc.*;


class EM implements At.a {
   private final EL afd;
   EM(EL var1) {
      this.afd = var1;
   }

   @Override
   public void onClick() {
      EL.a(this.afd).ce(!EL.a(this.afd).DV());
   }
}
