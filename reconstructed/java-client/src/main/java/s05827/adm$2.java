package mc;
import java.util.concurrent.Callable;

class adm$2 implements Callable<String> {
   private final adm this$0;
   private final afh val$blockIn;
   adm$2(adm var1, afh var2) {
      this.this$0 = var1;
      this.val$blockIn = var2;
   }

   public String call() {
      try {
         return String.format("ID #%d (%s // %s)", afh.a(this.val$blockIn), this.val$blockIn.a(), this.val$blockIn.getClass().getCanonicalName());
      } catch (Throwable var2) {
         return "ID #" + afh.a(this.val$blockIn);
      }
   }
}
