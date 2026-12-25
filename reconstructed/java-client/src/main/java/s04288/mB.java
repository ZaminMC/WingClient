package net.badlion.a;
import mc.*;


class mB implements At.a {
   private final mx FK;
   private final Yv FM;
   mB(mx var1, Yv var2) {
      this.FK = var1;
      this.FM = var2;
   }

   @Override
   public void onClick() {
      this.FK.Gu = this.FM;
      if (this.FK.GB == null) {
         this.FK.Gy.Bj().Bz().nF();
      }
   }
}
