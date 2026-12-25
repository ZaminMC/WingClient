package net.badlion.a;
import mc.*;


class tH implements At.a {
   private final tE Om;
   tH(tE var1) {
      this.Om = var1;
   }

   @Override
   public void onClick() {
      this.Om.close();
   }
}
