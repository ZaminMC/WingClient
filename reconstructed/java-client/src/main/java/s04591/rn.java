package net.badlion.a;
import mc.*;


class rn implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final ri Mc;
   private final int LC;
   rn(ri var1, int var2) {
      this.Mc = var1;
      this.LC = var2;
   }

   public Boolean oX() {
      return ri.b(this.Mc).getIndex() == this.LC;
   }
}
