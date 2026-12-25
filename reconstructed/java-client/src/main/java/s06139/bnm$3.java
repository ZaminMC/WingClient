package mc;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import net.badlion.a.db;

class bnm$3 implements FutureCallback<Object> {
   private final SettableFuture val$settablefuture;
   private final String val$hash;
   private final File val$file1;
   private final bnm this$0;
   bnm$3(bnm var1, File var2, String var3, SettableFuture var4) {
      this.this$0 = var1;
      this.val$file1 = var2;
      this.val$hash = var3;
      this.val$settablefuture = var4;
   }

   public void onSuccess(Object var1) {
      db.getInstance().fC().b(this.val$file1, this.val$hash);
      this.this$0.a(this.val$file1);
      this.val$settablefuture.set(null);
   }

   public void onFailure(Throwable var1) {
      this.val$settablefuture.setException(var1);
   }
}
