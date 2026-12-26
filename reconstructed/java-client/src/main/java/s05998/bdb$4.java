package mc;
import java.util.concurrent.Callable;

class bdb$4 implements Callable<String> {
   private final bdb this$0;
   bdb$4(bdb var1) {
      this.this$0 = var1;
   }

   public String call() {
      return bdb.c(this.this$0).G() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server";
   }
}
