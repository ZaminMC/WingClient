package mc;
import java.util.concurrent.Callable;

class ave$12 implements Callable<String> {
   private final ave this$0;
   ave$12(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      return this.this$0.m.getClass().getCanonicalName();
   }
}
