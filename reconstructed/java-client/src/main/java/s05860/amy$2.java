package mc;
import java.util.concurrent.Callable;

class amy$2 implements Callable<String> {
   private final amy this$0;
   private final cj val$pos;
   amy$2(amy var1, cj var2) {
      this.this$0 = var1;
      this.val$pos = var2;
   }

   public String call() {
      return c.a(this.val$pos);
   }
}
