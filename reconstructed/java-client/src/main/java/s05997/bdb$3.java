package mc;
import java.util.concurrent.Callable;

class bdb$3 implements Callable<String> {
   private final bdb this$0;
   bdb$3(bdb var1) {
      this.this$0 = var1;
   }

   public String call() {
      return bdb.c(this.this$0).h.w();
   }
}
