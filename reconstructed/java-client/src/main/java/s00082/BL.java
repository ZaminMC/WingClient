package net.badlion.a;
import mc.*;


final class BL extends Ch {
   public void accept(aCU var1) {
      this.d(var1);
   }
   public void accept(Object var1) {
      this.d((aCU)var1);
   }

   private final aCU BS;
   BL(aCU var1) {
      this.BS = var1;
   }

   public void d(aCU var1) {
      db.getInstance().fI().a(new ka(this.BS.brE() == null ? new aDi() : this.BS.brE(), this.BS, db.getInstance().eY().a(this.BS.bru(), this.BS.brv())), true);
   }
}
