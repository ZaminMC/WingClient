package mc;
import java.util.concurrent.Callable;
import net.badlion.client.Wrapper;

class b$1 implements Callable<String> {
   private final b this$0;
   b$1(b var1) {
      this.this$0 = var1;
   }

   public String call() {
      return "Badlion Client 1.8.9 " + Wrapper.getVersion();
   }
}
