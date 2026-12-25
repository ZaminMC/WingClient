package net.badlion.a;
import mc.*;


class Dt implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(java.lang.Object var1) {
      this.f((Boolean)(var1));
   }


   private final Ds acH;
   Dt(Ds var1) {
      this.acH = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         if (Dm.b(this.acH.acE).HX() == this.acH.Si) {
            Dm.b(this.acH.acE).cE("Dark");
         }

         Dm.b(this.acH.acE).k(this.acH.Si);
         Dm.b(this.acH.acE).m(this.acH.Si);
         Dm.a(this.acH.acE).yl();
      }
   }


}
