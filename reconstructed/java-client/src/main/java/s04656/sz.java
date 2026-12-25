package net.badlion.a;
import mc.*;


class sz implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final sv Nw;
   sz(sv var1) {
      this.Nw = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         db.minecraft.k(db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().aCa());
      }

      this.Nw.close();
      sv.a(this.Nw, false);
   }
}
