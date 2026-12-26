package mc;
import java.util.concurrent.Callable;

class akw$3 implements Callable<String> {
   private final akw this$0;
   akw$3(akw var1) {
      this.this$0 = var1;
   }

   public String call() {
      alz var1 = this.this$0.b.p(this.this$0.c);
      int var2 = var1.c().c(var1);
      if (var2 < 0) {
         return "Unknown? (Got " + var2 + ")";
      } else {
         String var3 = String.format("%4s", Integer.toBinaryString(var2)).replace(" ", "0");
         return String.format("%1$d / 0x%1$X / 0b%2$s", var2, var3);
      }
   }
}
