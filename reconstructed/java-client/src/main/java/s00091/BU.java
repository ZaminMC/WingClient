package net.badlion.a;
import mc.*;


final class BU extends Ch {
   public void accept(aCU var1) {
      this.d(var1);
   }
   public void accept(Object var1) {
      this.d((aCU)var1);
   }

   private final aCU BS;
   BU(aCU var1) {
      this.BS = var1;
   }

   public void d(aCU var1) {
      db.getInstance().fI().a(new ki(this.BS), true);
   }
}
