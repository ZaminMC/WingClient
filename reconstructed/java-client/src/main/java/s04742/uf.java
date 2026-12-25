package net.badlion.a;
import mc.*;


class uf implements At.a {
   private final uc OJ;
   uf(uc var1) {
      this.OJ = var1;
   }

   @Override
   public void onClick() {
      this.OJ.save();
      this.OJ.close();
   }
}
