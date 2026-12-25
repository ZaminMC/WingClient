package net.badlion.a;
import mc.*;


class tQ implements At.a {
   private final tO Op;
   tQ(tO var1) {
      this.Op = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().a(tL.class, false);
      this.Op.close();
   }
}
