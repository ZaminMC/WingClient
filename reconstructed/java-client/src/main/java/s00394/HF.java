package net.badlion.a;
import mc.*;


class HF implements Runnable {
   private final HE ajD;
   HF(HE var1) {
      this.ajD = var1;
   }

   @Override
   public void run() {
      String var1 = HE.a(this.ajD);
      HE.b(this.ajD).set(var1);
   }
}
