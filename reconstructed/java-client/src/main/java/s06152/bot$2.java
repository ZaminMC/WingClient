package mc;
import java.util.Set;

class bot$2 implements bmb {
   private final bot this$0;
   private final Set val$set;
   bot$2(bot var1, Set var2) {
      this.this$0 = var1;
      this.val$set = var2;
   }

   public void a(bmh var1) {
      for (jy var3 : (Iterable<jy>) this.val$set) {
         bmi var4 = var1.a(var3);
         bot.a(this.this$0).put(var3, var4);
      }
   }
}
