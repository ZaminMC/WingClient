package mc;
import java.util.concurrent.Callable;

class ll$6 implements Callable<String> {
   private final ll this$0;
   private final ek val$networkmanager;
   ll$6(ll var1, ek var2) {
      this.this$0 = var1;
      this.val$networkmanager = var2;
   }

   public String call() {
      return this.val$networkmanager.toString();
   }
}
