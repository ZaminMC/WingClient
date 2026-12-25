package net.badlion.a;
import mc.*;


class oo implements At.a {
   private final on HP;
   private final gm HN;
   private final Ay HO;
   oo(on var1, gm var2, Ay var3) {
      this.HP = var1;
      this.HN = var2;
      this.HO = var3;
   }

   @Override
   public void onClick() {
      this.HN.reset();
      this.HO.bj(true);
   }
}
