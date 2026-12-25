package net.badlion.a;
import mc.*;


class FL implements net.badlion.clientcommon.util.co<aCN> {
   public aCN get() {
      return this.rH();
   }

   private final FH agG;
   FL(FH var1) {
      this.agG = var1;
   }

   public aCN rH() {
      aCN var1 = FH.b(this.agG).nv().om().getTextColor();
      aCN var2 = FH.b(this.agG).nv().oh();
      return new aCN().K(var1).c(var2, FH.c(this.agG).bHo());
   }
}
