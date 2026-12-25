package mc;
import com.google.common.util.concurrent.FutureCallback;
import mc.iu.a;

class bcy$3$1$1 implements FutureCallback<Object> {
   private final bcy$3$1 this$2;
   bcy$3$1$1(bcy$3$1 var1) {
      this.this$2 = var1;
   }

   public void onSuccess(Object var1) {
      bcy.a(this.this$2.this$1.this$0).a(new iu(this.this$2.this$1.val$s1, a.a));
   }

   public void onFailure(Throwable var1) {
      bcy.a(this.this$2.this$1.this$0).a(new iu(this.this$2.this$1.val$s1, a.c));
   }
}
