package mc;
class bcy$3 implements Runnable {
   private final bcy this$0;
   private final String val$s1;
   private final String val$s;
   bcy$3(bcy var1, String var2, String var3) {
      this.this$0 = var1;
      this.val$s1 = var2;
      this.val$s = var3;
   }

   @Override
   public void run() {
      bcy.b(this.this$0)
         .a(new awy(new bcy$3$1(this), bnq.a("multiplayer.texturePrompt.line1", new Object[0]), bnq.a("multiplayer.texturePrompt.line2", new Object[0]), 0));
   }
}
