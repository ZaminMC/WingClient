package net.badlion.a;
import mc.*;


class Ee implements Runnable {
   private final Ed adt;
   Ee(Ed var1) {
      this.adt = var1;
   }

   @Override
   public void run() {
      try {
         lQ.a(Ec.a(this.adt.ads), Ec.b(this.adt.ads).zs());
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }
}
