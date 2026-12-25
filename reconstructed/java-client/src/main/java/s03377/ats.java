package net.badlion.a;
import mc.*;


class ats implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(java.lang.Object var1) {
      this.f((Boolean)(var1));
   }



   private final atn bZf;
   ats(atn var1) {
      this.bZf = var1;
   }

   public void f(Boolean var1) {
      atn.a(this.bZf, false);
      atn.a(this.bZf).bcv().setValue(var1);
      atn.c(this.bZf).update(var1);
   }
}
