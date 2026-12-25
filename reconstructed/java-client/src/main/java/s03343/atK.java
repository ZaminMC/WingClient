package net.badlion.a;
import mc.*;


class atK implements net.badlion.clientcommon.util.cx<atE.a> {


   public void update(net.badlion.a.atE.a var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((net.badlion.a.atE.a)var1);
   }

   private final atE cfo;
   atK(atE var1) {
      this.cfo = var1;
   }

   public void a(atE.a var1) {
      atE.a(this.cfo, var1);
      this.cfo.bgA();
   }
}
