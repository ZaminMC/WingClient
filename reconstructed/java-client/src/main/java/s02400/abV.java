package net.badlion.a;
import mc.*;


class abV implements net.badlion.clientcommon.util.cx<abU.a> {







   private final abU aVK;
   abV(abU var1) {
      this.aVK = var1;
   }

   public void update(abU.a var1) {
      abU.a(this.aVK).setValue(var1.getVal());
      abU.a(this.aVK, var1);
   }
}
