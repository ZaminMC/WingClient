package mc;
import java.util.concurrent.Callable;

class bec$4 implements Callable<String> {
   private final bec this$0;
   private final int val$finalI;
   bec$4(bec var1, int var2) {
      this.this$0 = var1;
      this.val$finalI = var2;
   }

   public String call() {
      return this.val$finalI == 0
         ? "MISC_TEXTURE"
         : (this.val$finalI == 1 ? "TERRAIN_TEXTURE" : (this.val$finalI == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + this.val$finalI));
   }
}
