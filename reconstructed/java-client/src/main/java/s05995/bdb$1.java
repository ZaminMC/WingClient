package mc;
import java.util.concurrent.Callable;

class bdb$1 implements Callable<String> {
   private final bdb this$0;
   bdb$1(bdb var1) {
      this.this$0 = var1;
   }

   public String call() {
      return bdb.a(this.this$0).size() + " total; " + bdb.a(this.this$0).toString();
   }
}
