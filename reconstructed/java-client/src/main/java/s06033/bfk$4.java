package mc;
import java.util.concurrent.Callable;

class bfk$4 implements Callable<String> {
   private final bfk this$0;
   private final avr val$scaledresolution;
   bfk$4(bfk var1, avr var2) {
      this.this$0 = var1;
      this.val$scaledresolution = var2;
   }

   public String call() {
      return String.format(
         "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d",
         this.val$scaledresolution.a(),
         this.val$scaledresolution.b(),
         bfk.a(this.this$0).d,
         bfk.a(this.this$0).e,
         this.val$scaledresolution.e()
      );
   }
}
