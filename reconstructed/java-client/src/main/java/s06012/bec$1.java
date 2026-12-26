package mc;
import java.util.concurrent.Callable;

class bec$1 implements Callable<String> {
   private final bec this$0;
   private final beb val$particle;
   bec$1(bec var1, beb var2) {
      this.this$0 = var1;
      this.val$particle = var2;
   }

   public String call() {
      return this.val$particle.toString();
   }
}
