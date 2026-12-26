package mc;
import java.util.concurrent.Callable;
import org.lwjgl.Sys;

class ave$15 implements Callable<String> {
   private final ave this$0;
   ave$15(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      return Sys.getVersion();
   }
}
