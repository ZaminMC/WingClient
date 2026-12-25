package mc;
import com.google.common.util.concurrent.Futures;
import mc.iu.a;

class bcy$3$1 implements awx {
   private final bcy$3 this$1;
   bcy$3$1(bcy$3 var1) {
      this.this$1 = var1;
   }

   public void a(boolean var1, int var2) {
      bcy.a(this.this$1.this$0, ave.A());
      if (var1) {
         if (bcy.b(this.this$1.this$0).D() != null) {
            bcy.b(this.this$1.this$0).D().a(bdeANames.a);
         }

         bcy.a(this.this$1.this$0).a(new iu(this.this$1.val$s1, a.d));
         Futures.addCallback(bcy.b(this.this$1.this$0).R().a(this.this$1.val$s, this.this$1.val$s1), new bcy$3$1$1(this));
      } else {
         if (bcy.b(this.this$1.this$0).D() != null) {
            bcy.b(this.this$1.this$0).D().a(bdeANames.b);
         }

         bcy.a(this.this$1.this$0).a(new iu(this.this$1.val$s1, a.b));
      }

      bdf.b(bcy.b(this.this$1.this$0).D());
      bcy.b(this.this$1.this$0).a((axu)null);
   }
}
