package net.badlion.a;
import mc.*;


class jM implements At.a {
   private final jL Cb;
   jM(jL var1) {
      this.Cb = var1;
   }

   @Override
   public void onClick() {
      this.Cb.close(true);
   }
}
