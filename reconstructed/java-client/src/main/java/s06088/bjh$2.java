package mc;
import java.util.concurrent.Callable;

class bjh$2 implements Callable<String> {
   private final bjh this$0;
   private final zx val$localvar_renderItemAndEffectIntoGUI_0;
   bjh$2(bjh var1, zx var2) {
      this.this$0 = var1;
      this.val$localvar_renderItemAndEffectIntoGUI_0 = var2;
   }

   public String call() {
      return String.valueOf(this.val$localvar_renderItemAndEffectIntoGUI_0.i());
   }
}
