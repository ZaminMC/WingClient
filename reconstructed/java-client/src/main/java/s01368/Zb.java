package net.badlion.a;
import mc.*;


class Zb implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final YY aSm;
   private final Zk aSj;
   Zb(YY var1, Zk var2) {
      this.aSm = var1;
      this.aSj = var2;
   }

   public void f(Boolean var1) {
      YY.aoz().update(var1);
      if (this.aSj.aoO() != null) {
         this.aSj.aoO().update(var1);
      }
   }
}
