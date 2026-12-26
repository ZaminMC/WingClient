package net.badlion.a;
import mc.*;


class BA implements At.a {
   private final Bz ZY;
   BA(Bz var1) {
      this.ZY = var1;
   }

   @Override
   public void onClick() {
      if (!this.ZY.Cf.equals(this.ZY.ZF.pX())) {
         this.ZY.ZF.b(this.ZY.Cf);
      } else {
         this.ZY.ZF.b((aCU)null);
      }
   }
}
