package mc;
import java.util.concurrent.Callable;

class adm$3 implements Callable<String> {
   private final adm this$0;
   adm$3(adm var1) {
      this.this$0 = var1;
   }

   public String a() {
      return this.this$0.j.size() + " total; " + this.this$0.j.toString();
   }
}
