package net.badlion.a;
import mc.*;


class IF implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final IB alj;
   private final int LC;
   IF(IB var1, int var2) {
      this.alj = var1;
      this.LC = var2;
   }

   public Boolean oX() {
      return IB.a(this.alj) == this.LC;
   }
}
