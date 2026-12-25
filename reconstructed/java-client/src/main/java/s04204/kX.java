package net.badlion.a;
import mc.*;


class kX implements At.a {
   private final kW Dx;
   kX(kW var1) {
      this.Dx = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().a(new lm(this.Dx), true);
   }
}
