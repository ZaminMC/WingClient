package net.badlion.a;
import mc.*;


class Hn implements At.a {
   private final Hk aja;
   private final UP aiZ;
   Hn(Hk var1, UP var2) {
      this.aja = var1;
      this.aiZ = var2;
   }

   @Override
   public void onClick() {
      if (this.aja.isSelected()) {
         db.getInstance().fC().wr().aBN();
      } else {
         db.getInstance().fC().wr().q(this.aiZ);
      }
   }
}
