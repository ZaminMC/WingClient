package net.badlion.a;
import mc.*;


class xY implements net.badlion.clientcommon.util.cx<aCN> {
   public void update(aCN var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((aCN)var1);
   }

   private final xU St;
   private final IS Sg;
   private final IR Si;
   xY(xU var1, IS var2, IR var3) {
      this.St = var1;
      this.Sg = var2;
      this.Si = var3;
   }

   public void f(aCN var1) {
      this.Sg.l(this.Si);
      this.St.yl();
   }
}
