package mc;
import java.util.concurrent.Callable;
import org.lwjgl.opengl.GL11;

class ave$16 implements Callable<String> {
   private final ave this$0;
   ave$16(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      return GL11.glGetString(7937) + " GL version " + GL11.glGetString(7938) + ", " + GL11.glGetString(7936);
   }
}
