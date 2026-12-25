package net.badlion.a;
import mc.*;


class mT implements net.badlion.clientcommon.util.cx<Yv> {
   public void update(Yv var1) {
      this.d(var1);
   }
   public void update(Object var1) {
      this.d((Yv)var1);
   }

   private final mR Gd;
   mT(mR var1) {
      this.Gd = var1;
   }

   public void d(Yv var1) {
      mR.a(this.Gd, var1);
      this.Gd.refresh();
   }
}
