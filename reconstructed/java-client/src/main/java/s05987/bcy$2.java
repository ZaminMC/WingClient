package mc;
import com.google.common.util.concurrent.FutureCallback;
import mc.iu.a;

class bcy$2 implements FutureCallback<Object> {
   private final bcy this$0;
   private final String val$s1;
   bcy$2(bcy var1, String var2) {
      this.this$0 = var1;
      this.val$s1 = var2;
   }

   public void onSuccess(Object var1) {
      bcy.a(this.this$0).a(new iu(this.val$s1, a.a));
   }

   public void onFailure(Throwable var1) {
      bcy.a(this.this$0).a(new iu(this.val$s1, a.c));
   }
}
