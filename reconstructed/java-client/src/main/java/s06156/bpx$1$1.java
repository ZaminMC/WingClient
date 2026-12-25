package mc;
import paulscode.sound.SoundSystemLogger;

class bpx$1$1 extends SoundSystemLogger {
   private final bpx$1 this$1;
   bpx$1$1(bpx$1 var1) {
      this.this$1 = var1;
   }

   public void message(String var1, int var2) {
      if (!var1.isEmpty()) {
         bpx.g().info(var1);
      }
   }

   public void importantMessage(String var1, int var2) {
      if (!var1.isEmpty()) {
         bpx.g().warn(var1);
      }
   }

   public void errorMessage(String var1, String var2, int var3) {
      if (!var2.isEmpty()) {
         bpx.g().error("Error in class '" + var1 + "'");
         bpx.g().error(var2);
      }
   }
}
