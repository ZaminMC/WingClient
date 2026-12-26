package mc;
import java.util.concurrent.Callable;

class dn$1 implements Callable<String> {
   private final dn this$0;
   private final String val$key;
   dn$1(dn var1, String var2) {
      this.this$0 = var1;
      this.val$key = var2;
   }

   public String call() {
      return eb.a[((eb)dn.b(this.this$0).get(this.val$key)).a()];
   }
}
