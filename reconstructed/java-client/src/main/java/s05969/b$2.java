package mc;
import java.util.concurrent.Callable;

class b$2 implements Callable<String> {
   private final b this$0;
   b$2(b var1) {
      this.this$0 = var1;
   }

   public String call() {
      return System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version");
   }
}
