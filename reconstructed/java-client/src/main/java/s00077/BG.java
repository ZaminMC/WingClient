package net.badlion.a;
import mc.*;


class BG implements At.a {
   private final Bz ZY;
   private final Ch ZK;
   BG(Bz var1, Ch var2) {
      this.ZY = var1;
      this.ZK = var2;
   }

   @Override
   public void onClick() {
      this.ZY.ZF.b(this.ZY.Cf);
      this.ZK.accept(this.ZY.Cf);
   }
}
