package net.badlion.a;
import mc.*;


class lM implements At.a {
   private final lF DV;
   lM(lF var1) {
      this.DV = var1;
   }

   @Override
   public void onClick() {
      this.DV.close();
      db.getInstance().fI().a(lN.class, true);
   }
}
