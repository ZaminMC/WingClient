package mc;
class bho$3 implements Runnable {
   private final bho this$0;
   private final adf val$player;
   private final bfd val$localvar_uploadChunk_1;
   private final bht val$chunkRenderer;
   private final bhq val$compiledChunkIn;
   bho$3(bho var1, adf var2, bfd var3, bht var4, bhq var5) {
      this.this$0 = var1;
      this.val$player = var2;
      this.val$localvar_uploadChunk_1 = var3;
      this.val$chunkRenderer = var4;
      this.val$compiledChunkIn = var5;
   }

   @Override
   public void run() {
      this.this$0.a(this.val$player, this.val$localvar_uploadChunk_1, this.val$chunkRenderer, this.val$compiledChunkIn);
   }
}
