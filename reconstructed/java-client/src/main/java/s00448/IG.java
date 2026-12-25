package net.badlion.a;
import mc.*;


class IG implements At.a {
   private final IB alj;
   private final int LC;
   IG(IB var1, int var2) {
      this.alj = var1;
      this.LC = var2;
   }

   @Override
   public void onClick() {
      this.alj.bt(this.LC);
   }
}
