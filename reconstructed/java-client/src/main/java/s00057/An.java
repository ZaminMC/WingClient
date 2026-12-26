package net.badlion.a;
import mc.*;


class An implements net.badlion.clientcommon.util.cx<VL> {





   private final Ak Yb;
   private final VL Yc;
   An(Ak var1, VL var2) {
      this.Yb = var1;
      this.Yc = var2;
   }

   public void update(VL var1) {
      if (db.getInstance().fo().lW(var1.getUsername())) {
         Ak.a(this.Yb).c(this.Yc.getPlayerUUID());
         this.Yb.i(this.Yc);
         this.Yb.bX(false);
         this.Yb.Bl();
      }
   }
}
