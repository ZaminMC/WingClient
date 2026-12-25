package net.badlion.a;
import mc.*;


class atA implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final atn bZf;
   atA(atn var1) {
      this.bZf = var1;
   }

   public void f(Boolean var1) {
      atn.a(this.bZf, true);
      atn.d(this.bZf).setValue(var1);
      atn.c(this.bZf).update(var1);
   }
}
