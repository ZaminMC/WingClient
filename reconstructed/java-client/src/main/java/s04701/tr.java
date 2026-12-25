package net.badlion.a;
import mc.*;


class tr implements At.a {
   private final tq Ob;
   tr(tq var1) {
      this.Ob = var1;
   }

   @Override
   public void onClick() {
      this.Ob.close();
   }
}
