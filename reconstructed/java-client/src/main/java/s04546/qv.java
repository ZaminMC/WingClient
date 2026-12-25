package net.badlion.a;
import mc.*;


class qv implements At.a {
   private final qt LB;
   qv(qt var1) {
      this.LB = var1;
   }

   @Override
   public void onClick() {
      qt.b(this.LB).a(Gw.a.BACKWARD);
      qt.a(this.LB, false);
   }
}
