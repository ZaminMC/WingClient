package net.badlion.a;
import mc.*;


class atD implements net.badlion.clientcommon.util.cx<atn.a> {


   public void update(net.badlion.a.atn.a var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((net.badlion.a.atn.a)var1);
   }

   private final atn bZf;
   atD(atn var1) {
      this.bZf = var1;
   }

   public void a(atn.a var1) {
      atn.a(this.bZf, var1);
      this.bZf.bfz();
      atn.a(this.bZf).bfz();
   }
}
