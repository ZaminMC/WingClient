package net.badlion.a;
import mc.*;


class ay implements net.badlion.clientcommon.util.ac<Qe> {
   public void accept(Qe var1) {
      this.a(var1);
   }
   public void accept(Object var1) {
      this.a((Qe)var1);
   }

   private final av eQ;
   ay(av var1) {
      this.eQ = var1;
   }

   public void a(Qe var1) {
      var1.render(this.eQ.l, this.eQ.m);
   }
}
