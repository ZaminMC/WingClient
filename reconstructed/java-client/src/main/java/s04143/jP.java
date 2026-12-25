package net.badlion.a;
import mc.*;


class jP implements At.a {
   private final jL Cb;
   private final net.badlion.clientcommon.util.cx Cd;
   jP(jL var1, net.badlion.clientcommon.util.cx var2) {
      this.Cb = var1;
      this.Cd = var2;
   }

   @Override
   public void onClick() {
      this.Cd.update(true);
   }
}
