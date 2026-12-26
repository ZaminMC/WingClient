package net.badlion.a;
import mc.*;


class ats implements net.badlion.clientcommon.util.cx<Boolean> {





   private final atn bZf;
   ats(atn var1) {
      this.bZf = var1;
   }

   public void update(Boolean var1) {
      atn.a(this.bZf, false);
      atn.a(this.bZf).bcv().setValue(var1);
      atn.c(this.bZf).update(var1);
   }
}
