package net.badlion.a;
import mc.*;


class Br implements net.badlion.clientcommon.util.cx<aCN> {
   public void update(aCN var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((aCN)var1);
   }

   private final Bk ZI;
   Br(Bk var1) {
      this.ZI = var1;
   }

   public void f(aCN var1) {
      this.ZI.Cf.awq();
      db.getInstance().eY().P(this.ZI.Cf);
   }
}
