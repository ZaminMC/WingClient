package mc;
class bnm$2 implements Runnable {
   private final bnm this$0;
   private final ave val$minecraft;
   private final axr val$guiscreenworking;
   bnm$2(bnm var1, ave var2, axr var3) {
      this.this$0 = var1;
      this.val$minecraft = var2;
      this.val$guiscreenworking = var3;
   }

   @Override
   public void run() {
      this.val$minecraft.a(this.val$guiscreenworking);
   }
}
