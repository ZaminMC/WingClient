package net.badlion.a;
import mc.*;


class Dr implements net.badlion.clientcommon.util.cx<Boolean> {




   private final Dq acG;
   Dr(Dq var1) {
      this.acG = var1;
   }

   public void update(Boolean var1) {
      if (var1) {
         boolean var2 = Dm.b(this.acG.acE).HX() == Dq.access_Si(this.acG);
         IR var3 = Dm.b(this.acG.acE).cD(Dq.access_Si(this.acG).Hy().getName());
         if (var3 == null) {
            var3 = Dm.b(this.acG.acE).cD("Lite");
         }

         if (var3 != null) {
            IR var4 = var3.Hy();
            String var5 = db.iR.toJson(var3);
            Jx var6 = (Jx)db.iR.fromJson(var5, Jx.class);
            var6.setName(Dq.access_Si(this.acG).getName());
            var6.i(var4);
            var6.cJ(true);
            var6.cK(db.eX());
            var4.h(var6);
            var6.GI();
            Dm.b(this.acG.acE).k(Dq.access_Si(this.acG));
            Dm.b(this.acG.acE).j(var6);
            Dm.b(this.acG.acE).l(var6);
            if (var2) {
               Dm.b(this.acG.acE).cE(Dq.access_Si(this.acG).getName());
               db.getInstance().fu().O(var6.getName());
               db.getInstance().fB();
            }
         }

         Dm.a(this.acG.acE).yl();
      }
   }


}
