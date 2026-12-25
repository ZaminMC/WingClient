package net.badlion.a;
import mc.*;


class BJ implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final BI aaa;
   BJ(BI var1) {
      this.aaa = var1;
   }

   public void f(Boolean var1) {
      this.aaa.ZN.update(var1);
   }
}
