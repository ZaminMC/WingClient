package net.badlion.a;
import mc.*;


class vg implements net.badlion.clientcommon.util.cx<uT.a> {


   public void update(net.badlion.a.uT.a var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((net.badlion.a.uT.a)var1);
   }

   private final uT PZ;
   vg(uT var1) {
      this.PZ = var1;
   }

   public void b(uT.a var1) {
      this.PZ.PL = var1;
      this.PZ.xf();
      db.getInstance().fu().a(var1);
   }
}
