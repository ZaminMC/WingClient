package mc;
import java.util.concurrent.Callable;

class bmj$1 implements Callable<String> {
   private final bmj this$0;
   private final bmk val$finalTextureObj;
   bmj$1(bmj var1, bmk var2) {
      this.this$0 = var1;
      this.val$finalTextureObj = var2;
   }

   public String call() {
      return this.val$finalTextureObj.getClass().getName();
   }
}
