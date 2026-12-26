package mc;
import java.util.concurrent.Callable;

class bfr$1 implements Callable<String> {
   private final bfr this$0;
   private final double val$xCoord;
   private final double val$yCoord;
   private final double val$zCoord;
   bfr$1(bfr var1, double var2, double var4, double var6) {
      this.this$0 = var1;
      this.val$xCoord = var2;
      this.val$yCoord = var4;
      this.val$zCoord = var6;
   }

   public String call() {
      return c.a(this.val$xCoord, this.val$yCoord, this.val$zCoord);
   }
}
