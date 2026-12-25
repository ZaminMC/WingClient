package net.badlion.a;
import mc.*;


class xn implements Runnable {
   private final xm RZ;
   private final aAn RY;
   xn(xm var1, aAn var2) {
      this.RZ = var1;
      this.RY = var2;
   }

   @Override
   public void run() {
      this.RZ.RV.BX.a(new zV.a(this.RY.getName(), this.RZ.RV.a(xa.f(this.RZ.RV), this.RY, false)));
      this.RZ.RV.BX.Bl();
   }
}
