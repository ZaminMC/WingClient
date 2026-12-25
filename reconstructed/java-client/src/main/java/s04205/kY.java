package net.badlion.a;
import mc.*;


class kY implements At.a {
   private final kW Dx;
   private final UD Dy;
   kY(kW var1, UD var2) {
      this.Dx = var1;
      this.Dy = var2;
   }

   @Override
   public void onClick() {
      kW.e(this.Dx, this.Dy);
   }
}
