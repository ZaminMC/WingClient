package net.badlion.a;
import mc.*;


class xI implements net.badlion.clientcommon.util.cx<aCN> {
   public void update(aCN var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((aCN)var1);
   }

   private final xG Sj;
   private final IS Sg;
   private final IR Si;
   xI(xG var1, IS var2, IR var3) {
      this.Sj = var1;
      this.Sg = var2;
      this.Si = var3;
   }

   public void f(aCN var1) {
      this.Sg.l(this.Si);
      this.Sj.yl();
   }
}
