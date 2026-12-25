package net.badlion.a;
import mc.*;


class uC implements At.a {
   private final uB Pq;
   uC(uB var1) {
      this.Pq = var1;
   }

   @Override
   public void onClick() {
      this.Pq.close();
      db.getInstance().fI().f(new uM());
   }
}
