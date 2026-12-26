package mc;
import java.util.concurrent.Callable;

class akw$1 implements Callable<String> {
   private final akw this$0;
   akw$1(akw var1) {
      this.this$0 = var1;
   }

   public String call() {
      return (String)akw.G().get(this.this$0.getClass()) + " // " + this.this$0.getClass().getCanonicalName();
   }
}
