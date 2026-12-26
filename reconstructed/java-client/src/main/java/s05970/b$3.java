package mc;
import java.util.concurrent.Callable;

class b$3 implements Callable<String> {
   private final b this$0;
   b$3(b var1) {
      this.this$0 = var1;
   }

   public String call() {
      return System.getProperty("java.version") + ", " + System.getProperty("java.vendor");
   }
}
