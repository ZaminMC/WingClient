package net.badlion.a;
import mc.*;


class hH implements At.a {
   private final hm Ap;
   hH(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      this.Ap.close();
      db.getInstance().fI().k(nc.rb());
   }
}
