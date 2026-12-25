package net.badlion.a;
import mc.*;


class atL implements net.badlion.clientcommon.util.cx<net.badlion.a.aui> {
   public void update(aui var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((aui)var1);
   }

   private final atE cfo;
   atL(atE var1) {
      this.cfo = var1;
   }

   public void a(net.badlion.a.aui var1) {
      atE.a(this.cfo, var1);
      this.cfo.bgA();
   }
}
