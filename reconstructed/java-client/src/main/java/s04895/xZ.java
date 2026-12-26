package net.badlion.a;
import mc.*;


class xZ implements net.badlion.clientcommon.util.cx<aCN> {





   private final xU St;
   private final aCN Sk;
   xZ(xU var1, aCN var2) {
      this.St = var1;
      this.Sk = var2;
   }

   public void update(aCN var1) {
      if (!this.Sk.isEnabled()) {
         this.Sk.setEnabled(true);
      }
   }
}
