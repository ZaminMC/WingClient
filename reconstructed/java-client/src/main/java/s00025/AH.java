package net.badlion.a;
import mc.*;


class AH implements At.a {
   private final AE YF;
   private final Object YG;
   AH(AE var1, Object var2) {
      this.YF = var1;
      this.YG = var2;
   }

   @Override
   public void onClick() {
      AE.a(this.YF).update(this.YG);
   }
}
