package mc;
import java.util.concurrent.Callable;

class bec$3 implements Callable<String> {
   private final bec this$0;
   private final beb val$entityfx;
   bec$3(bec var1, beb var2) {
      this.this$0 = var1;
      this.val$entityfx = var2;
   }

   public String call() {
      return this.val$entityfx.toString();
   }
}
