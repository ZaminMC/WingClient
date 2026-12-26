package net.badlion.a;
import mc.*;


class xJ implements net.badlion.clientcommon.util.cx<aCN> {





   private final xG Sj;
   private final aCN Sk;
   xJ(xG var1, aCN var2) {
      this.Sj = var1;
      this.Sk = var2;
   }

   public void update(aCN var1) {
      if (!this.Sk.isEnabled()) {
         this.Sk.setEnabled(true);
      }
   }
}
