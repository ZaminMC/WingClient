package net.badlion.a;
import mc.*;


class iw implements At.a {
   private final ir Bl;
   private final String Bk;
   iw(ir var1, String var2) {
      this.Bl = var1;
      this.Bk = var2;
   }

   @Override
   public void onClick() {
      db.minecraft.dI(this.Bk);
   }
}
