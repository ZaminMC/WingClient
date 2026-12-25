package net.badlion.a;
import mc.*;


class Za implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final YY aSm;
   private final Zl aSh;
   Za(YY var1, Zl var2) {
      this.aSm = var1;
      this.aSh = var2;
   }

   public void f(Boolean var1) {
      YY.aoz().update(var1);
      this.aSh.aoO().update(var1);
   }
}
