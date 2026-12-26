package mc;
import java.util.concurrent.Callable;

class amy$1 implements Callable<String> {
   private final amy this$0;
   private final int val$x;
   private final int val$y;
   private final int val$z;
   amy$1(amy var1, int var2, int var3, int var4) {
      this.this$0 = var1;
      this.val$x = var2;
      this.val$y = var3;
      this.val$z = var4;
   }

   public String call() {
      return c.a(new cj(this.this$0.a * 16 + this.val$x, this.val$y, this.this$0.b * 16 + this.val$z));
   }
}
