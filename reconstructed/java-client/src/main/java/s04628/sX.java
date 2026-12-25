package net.badlion.a;
import mc.*;


class sX implements net.badlion.clientcommon.util.co<gN> {
   public gN get() {
      return this.oY();
   }

   private final sA NK;
   sX(sA var1) {
      this.NK = var1;
   }

   public gN oY() {
      agf var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
      return var1.azn().running ? gP.xh : gP.xg;
   }
}
