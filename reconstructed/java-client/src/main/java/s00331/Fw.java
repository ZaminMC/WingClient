package net.badlion.a;
import mc.*;


class Fw implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final Fv agh;
   Fw(Fv var1) {
      this.agh = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.agh.agg.GR.setModAdded(false);
         this.agh.agg.GR.setEnabled(false);
         this.agh.agg.GV.sd();
         this.agh.agg.GV.sa();
         this.agh.agg.GV.sh();
         db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Mods")).lN(LC.b("Successfully removed {0}", this.agh.agg.GR.getDisplayName())).byS());
      }
   }
}
