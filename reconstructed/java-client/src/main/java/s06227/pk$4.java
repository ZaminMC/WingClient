package mc;
import java.util.concurrent.Callable;

class pk$4 implements Callable<String> {
   private final pk this$0;
   pk$4(pk var1) {
      this.this$0 = var1;
   }

   public String call() {
      return this.this$0.m.toString();
   }
}
