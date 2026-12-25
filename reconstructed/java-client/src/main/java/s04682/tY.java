package net.badlion.a;
import mc.*;


class tY implements At.a {
   private final tX Ov;
   tY(tX var1) {
      this.Ov = var1;
   }

   @Override
   public void onClick() {
      tX.a(this.Ov, true);
      this.Ov.close();
   }
}
