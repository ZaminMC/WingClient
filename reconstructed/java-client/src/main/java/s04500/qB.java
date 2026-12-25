package net.badlion.a;
import mc.*;


class qB implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final qt LB;
   private final int LC;
   qB(qt var1, int var2) {
      this.LB = var1;
      this.LC = var2;
   }

   public Boolean oX() {
      return this.LC == qt.b(this.LB).getIndex();
   }
}
