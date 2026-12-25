package net.badlion.a;
import mc.*;


class ajO implements Runnable {
   private final ajI bpY;
   private final adM bqe;
   private final String bqf;
   private final Runnable bqg;
   ajO(ajI var1, adM var2, String var3, Runnable var4) {
      this.bpY = var1;
      this.bqe = var2;
      this.bqf = var3;
      this.bqg = var4;
   }

   @Override
   public void run() {
      try {
         this.bqe.accept(this.bpY.hj(this.bqf));
      } catch (Exception var2) {
         this.bqg.run();
      }
   }
}
