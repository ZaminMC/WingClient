package mc;
class ave$11 extends Thread {
   private final ave this$0;
   ave$11(ave var1, String var2) {
      super(var2);
      this.this$0 = var1;
   }

   @Override
   public void run() {
      while (this.this$0.B) {
         try {
            Thread.sleep(2147483647L);
         } catch (InterruptedException var2) {
         }
      }
   }
}
