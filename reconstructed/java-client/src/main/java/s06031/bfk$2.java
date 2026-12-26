package mc;
import java.util.concurrent.Callable;

class bfk$2 implements Callable<String> {
   private final bfk this$0;
   bfk$2(bfk var1) {
      this.this$0 = var1;
   }

   public String call() {
      return bfk.a(this.this$0).m.getClass().getCanonicalName();
   }
}
