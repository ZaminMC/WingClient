package net.badlion.a;
import mc.*;


class sz implements net.badlion.clientcommon.util.cx<Boolean> {





   private final sv Nw;
   sz(sv var1) {
      this.Nw = var1;
   }

   public void update(Boolean var1) {
      if (var1) {
         db.minecraft.k(db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().aCa());
      }

      this.Nw.close();
      sv.a(this.Nw, false);
   }
}
