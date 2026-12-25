package mc;
import java.util.concurrent.Callable;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.main.Launch;

class b$8 implements Callable<String> {
   private final b this$0;
   b$8(b var1) {
      this.this$0 = var1;
   }

   public String call() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BLC Version: ").append(Wrapper.getVersion()).append("\n");
      var1.append("OF: ").append(Launch.OPTIFINE_LOADED).append("\n");
      var1.append("OF VER: ").append(Launch.OPTIFINE_VERSION).append("\n");
      var1.append("Width: ").append(db.minecraft.UF()).append("\n");
      var1.append("Height: ").append(db.minecraft.UG()).append("\n");
      var1.append("Buffer Width: ").append(db.minecraft.UH()).append("\n");
      var1.append("Buffer Height: ").append(db.minecraft.UI()).append("\n");
      var1.append("FullScreen: ").append(ave.A().K()).append("\n");
      var1.append("Last Server: ").append("\n");
      if (awz.lastServer != null) {
         var1.append("   IP: ").append(awz.lastServer.b).append("\n");
         var1.append("   Name: ").append(awz.lastServer.a).append("\n");
         var1.append("   MOTD: ").append(awz.lastServer.d).append("\n");
      }

      var1.append("\n-----------------\n");
      return var1.toString();
   }
}
