package mc;
import com.google.common.base.Predicate;
import java.net.IDN;

class axi$1 implements Predicate<String> {
   private final axi this$0;
   axi$1(axi var1) {
      this.this$0 = var1;
   }

   public boolean apply(String var1) {
      if (var1.length() == 0) {
         return true;
      } else {
         String[] var2 = var1.split(":");
         if (var2.length == 0) {
            return true;
         } else {
            try {
               String var3 = IDN.toASCII(var2[0]);
               return true;
            } catch (IllegalArgumentException var4) {
               return false;
            }
         }
      }
   }
}
