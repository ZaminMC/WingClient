package net.badlion.a;
import mc.*;


class ax implements net.badlion.clientcommon.util.ac<Qf> {
   public void accept(Qf var1) {
      this.a(var1);
   }
   public void accept(Object var1) {
      this.a((Qf)var1);
   }

   private final av eQ;
   ax(av var1) {
      this.eQ = var1;
   }

   public void a(Qf var1) {
      var1.render(this.eQ.l, this.eQ.m);
   }
}
