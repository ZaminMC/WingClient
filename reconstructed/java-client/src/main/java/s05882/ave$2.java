package mc;
import java.util.concurrent.Callable;
import net.minecraft.client.ClientBrandRetriever;

class ave$2 implements Callable<String> {
   private final ave this$0;
   ave$2(ave var1) {
      this.this$0 = var1;
   }

   public String call() {
      String var1 = ClientBrandRetriever.getClientModName();
      return !var1.equals("vanilla")
         ? "Definitely; Client brand changed to '" + var1 + "'"
         : (ave.class.getSigners() == null ? "Very likely; Jar signature invalidated" : "Probably not. Jar signature remains and client brand is untouched.");
   }
}
