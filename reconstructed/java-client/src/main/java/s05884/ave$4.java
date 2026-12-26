package mc;
import java.util.concurrent.Callable;

class ave$4 implements Callable<String> {
   private final ave this$0;
   ave$4(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : this.this$0.t.k) {
         if (var1.length() > 0) {
            var1.append(", ");
         }

         var1.append(var3);
         if (this.this$0.t.l.contains(var3)) {
            var1.append(" (incompatible)");
         }
      }

      return var1.toString();
   }
}
