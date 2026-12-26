package mc;
import java.util.concurrent.Callable;

class akw$2 implements Callable<String> {
   private final akw this$0;
   akw$2(akw var1) {
      this.this$0 = var1;
   }

   public String call() {
      int var1 = afh.a(this.this$0.b.p(this.this$0.c).c());

      try {
         return String.format("ID #%d (%s // %s)", var1, afh.c(var1).a(), afh.c(var1).getClass().getCanonicalName());
      } catch (Throwable var3) {
         return "ID #" + var1;
      }
   }
}
