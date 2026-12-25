package net.badlion.a;
import mc.*;


class hG implements At.a {
   private final hm Ap;
   hG(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      this.Ap.close();
      db.getInstance().fI().k(kw.class);
   }
}
