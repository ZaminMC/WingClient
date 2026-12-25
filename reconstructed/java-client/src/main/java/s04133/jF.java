package net.badlion.a;
import mc.*;


class jF extends Ch {
   public void accept(aCU var1) {
      this.d(var1);
   }
   public void accept(Object var1) {
      this.d((aCU)var1);
   }

   private final jn BR;
   private final aCU BS;
   jF(jn var1, aCU var2) {
      this.BR = var1;
      this.BS = var2;
   }

   public void d(aCU var1) {
      db.getInstance().fI().a(new ka(this.BS.brE() == null ? new aDi() : this.BS.brE(), this.BS, db.getInstance().eY().a(this.BS.bru(), this.BS.brv())), true);
   }
}
