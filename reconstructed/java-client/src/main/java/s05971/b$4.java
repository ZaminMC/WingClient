package mc;
import java.util.concurrent.Callable;

class b$4 implements Callable<String> {
   private final b this$0;
   b$4(b var1) {
      this.this$0 = var1;
   }

   public String call() {
      return System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor");
   }
}
