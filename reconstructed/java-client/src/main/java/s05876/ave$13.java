package mc;
import java.util.concurrent.Callable;

class ave$13 implements Callable<String> {
   private final ave this$0;
   ave$13(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      return this.this$0.m.getClass().getCanonicalName();
   }
}
