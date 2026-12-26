package mc;
import java.util.concurrent.Callable;

class adm$1 implements Callable<String> {
   private final adm this$0;
   private final cj val$pos;
   adm$1(adm var1, cj var2) {
      this.this$0 = var1;
      this.val$pos = var2;
   }

   public String call() {
      return c.a(this.val$pos);
   }
}
