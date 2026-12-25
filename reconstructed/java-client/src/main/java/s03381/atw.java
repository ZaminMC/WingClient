package net.badlion.a;
import mc.*;


class atw implements net.badlion.clientcommon.util.cx<aCN> {
   public void update(aCN var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((aCN)var1);
   }

   private final atn bZf;
   atw(atn var1) {
      this.bZf = var1;
   }

   public void f(aCN var1) {
      atn.a(this.bZf, false);
   }
}
