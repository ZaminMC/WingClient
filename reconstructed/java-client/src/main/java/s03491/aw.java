package net.badlion.a;
import mc.*;


class aw implements net.badlion.clientcommon.util.ac<PW> {
   public void accept(PW var1) {
      this.a(var1);
   }
   public void accept(Object var1) {
      this.a((PW)var1);
   }

   private final av eQ;
   aw(av var1) {
      this.eQ = var1;
   }

   public void a(PW var1) {
      var1.aI(this.eQ.l, this.eQ.m);
   }
}
