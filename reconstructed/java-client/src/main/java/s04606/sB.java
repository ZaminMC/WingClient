package net.badlion.a;
import mc.*;


class sB implements net.badlion.clientcommon.util.co<gN> {
   public gN get() {
      return this.oY();
   }

   private final sA NK;
   private final agf NJ;
   sB(sA var1, agf var2) {
      this.NK = var1;
      this.NJ = var2;
   }

   public gN oY() {
      aga var1 = db.getInstance().fC().ayt();
      return var1.ayV() != aig.PLAY && !this.NJ.azn().running ? gP.xg : gP.xh;
   }
}
