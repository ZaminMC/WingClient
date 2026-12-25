package mc;
class bho$1 implements Runnable {
   private final bho this$0;
   private final bhn val$chunkcompiletaskgenerator;
   bho$1(bho var1, bhn var2) {
      this.this$0 = var1;
      this.val$chunkcompiletaskgenerator = var2;
   }

   @Override
   public void run() {
      bho.a(this.this$0).remove(this.val$chunkcompiletaskgenerator);
   }
}
