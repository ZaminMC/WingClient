package net.badlion.a;
import mc.*;


class BE implements net.badlion.clientcommon.util.cx<aCN> {
   public void update(aCN var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((aCN)var1);
   }

   private final Bz ZY;
   BE(Bz var1) {
      this.ZY = var1;
   }

   public void f(aCN var1) {
      this.ZY.Cf.awq();
      db.getInstance().eY().P(this.ZY.Cf);
   }
}
