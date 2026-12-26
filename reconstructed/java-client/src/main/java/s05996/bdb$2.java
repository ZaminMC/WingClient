package mc;
import java.util.concurrent.Callable;

class bdb$2 implements Callable<String> {
   private final bdb this$0;
   bdb$2(bdb var1) {
      this.this$0 = var1;
   }

   public String call() {
      return bdb.b(this.this$0).size() + " total; " + bdb.b(this.this$0).toString();
   }
}
