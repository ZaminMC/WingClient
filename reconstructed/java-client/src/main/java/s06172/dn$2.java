package mc;
import java.util.concurrent.Callable;

class dn$2 implements Callable<String> {
   private final dn this$0;
   private final int val$expectedType;
   dn$2(dn var1, int var2) {
      this.this$0 = var1;
      this.val$expectedType = var2;
   }

   public String call() {
      return eb.a[this.val$expectedType];
   }
}
