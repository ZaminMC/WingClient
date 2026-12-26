package mc;
import java.util.concurrent.Callable;
import org.lwjgl.input.Mouse;

class bfk$3 implements Callable<String> {
   private final bfk this$0;
   private final int val$k1;
   private final int val$l1;
   bfk$3(bfk var1, int var2, int var3) {
      this.this$0 = var1;
      this.val$k1 = var2;
      this.val$l1 = var3;
   }

   public String call() {
      return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", this.val$k1, this.val$l1, Mouse.getX(), Mouse.getY());
   }
}
