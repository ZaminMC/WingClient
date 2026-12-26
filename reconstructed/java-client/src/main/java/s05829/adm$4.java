package mc;
import java.util.concurrent.Callable;

class adm$4 implements Callable<String> {
   private final adm this$0;
   adm$4(adm var1) {
      this.this$0 = var1;
   }

   public String call() {
      return this.this$0.v.f();
   }
}
