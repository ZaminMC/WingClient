package net.badlion.a;
import mc.*;


class tJ implements At.a {
   private final tI On;
   tJ(tI var1) {
      this.On = var1;
   }

   @Override
   public void onClick() {
      this.On.close();
   }
}
