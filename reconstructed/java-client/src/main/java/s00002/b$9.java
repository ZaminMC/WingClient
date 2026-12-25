package mc;
import java.util.concurrent.Callable;
import net.badlion.a.db;
import net.badlion.client.Wrapper;

class b$9 implements Callable<String> {
   private final b this$0;
   b$9(b var1) {
      this.this$0 = var1;
   }

   public String call() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Name: " + Wrapper.getInstance().getActiveModProfile().getModProfileInfo().getName());
      var1.append("\n-----------------\n");
      var1.append(db.iR.toJson(Wrapper.getInstance().getActiveModProfile()));
      var1.append("\n--------------\n");
      return var1.toString();
   }
}
