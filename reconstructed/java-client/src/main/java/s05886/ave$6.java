package mc;
import java.util.concurrent.Callable;

class ave$6 implements Callable<String> {
   private final ave this$0;
   ave$6(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      return this.this$0.A.a ? this.this$0.A.c() : "N/A (disabled)";
   }
}
