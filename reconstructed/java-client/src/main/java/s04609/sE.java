package net.badlion.a;
import mc.*;


class sE implements At.a {
   private final sA NK;
   sE(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().fI().d(new ts(this.NK), true);
   }
}
