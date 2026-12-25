package mc;
import com.google.common.util.concurrent.FutureCallback;
import mc.iu.a;
import java.io.File;
import net.badlion.a.db;

class bcy$1 implements FutureCallback<Object> {
   private final String val$s1;
   private final File val$file2;
   private final bcy this$0;
   bcy$1(bcy var1, File var2, String var3) {
      this.this$0 = var1;
      this.val$file2 = var2;
      this.val$s1 = var3;
   }

   public void onSuccess(Object var1) {
      db.getInstance().fC().b(this.val$file2, this.val$s1);
      bcy.a(this.this$0).a(new iu(this.val$s1, a.a));
   }

   public void onFailure(Throwable var1) {
      bcy.a(this.this$0).a(new iu(this.val$s1, a.c));
   }
}
