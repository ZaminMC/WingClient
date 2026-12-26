package mc;
import java.util.concurrent.Callable;

class bmh$3 implements Callable<String> {
   private final bmh this$0;
   private final bmi val$textureatlassprite1;
   bmh$3(bmh var1, bmi var2) {
      this.this$0 = var1;
      this.val$textureatlassprite1 = var2;
   }

   public String call() {
      return this.val$textureatlassprite1.k() + " frames";
   }
}
