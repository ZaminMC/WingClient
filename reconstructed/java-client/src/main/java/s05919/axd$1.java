package mc;
import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;

class axd$1 implements Predicate<String> {
   private final axd this$0;
   axd$1(axd var1) {
      this.this$0 = var1;
   }

   public boolean apply(String var1) {
      Float var2 = Floats.tryParse(var1);
      return var1.length() == 0 || var2 != null && Floats.isFinite(var2) && var2 >= 0.0F;
   }
}
