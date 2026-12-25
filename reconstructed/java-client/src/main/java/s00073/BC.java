package net.badlion.a;
import mc.*;


class BC implements net.badlion.clientcommon.util.co<aCN> {
   public aCN get() {
      return this.rH();
   }

   private final Bz ZY;
   BC(Bz var1) {
      this.ZY = var1;
   }

   public aCN rH() {
      return this.ZY.Cf.isLocked() ? new aCN(-11513776) : aCN.afV;
   }
}
