package mc;
import java.util.concurrent.Callable;

class pk$1 implements Callable<String> {
   private final pk this$0;
   pk$1(pk var1) {
      this.this$0 = var1;
   }

   public String call() {
      return pm.b(this.this$0) + " (" + this.this$0.getClass().getCanonicalName() + ")";
   }
}
