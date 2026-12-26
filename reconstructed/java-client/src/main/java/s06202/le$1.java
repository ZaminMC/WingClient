package mc;
import com.google.common.base.Predicate;

class le$1 implements Predicate<pr> {
   private final le this$0;
   le$1(le var1) {
      this.this$0 = var1;
   }

   public boolean apply(pr var1) {
      return var1 != null && var1.ai() && this.this$0.i(var1.c());
   }
}
