package mc;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;

class bnp$3$1 implements Runnable {
   private final Map val$map;
   private final bnp$3 this$1;
   bnp$3$1(bnp$3 var1, Map var2) {
      this.this$1 = var1;
      this.val$map = var2;
   }

   @Override
   public void run() {
      if (this.val$map.containsKey(Type.SKIN)) {
         this.this$1.this$0.a((MinecraftProfileTexture)this.val$map.get(Type.SKIN), Type.SKIN, this.this$1.val$skinAvailableCallback);
      }

      if (this.val$map.containsKey(Type.CAPE)) {
         this.this$1.this$0.a((MinecraftProfileTexture)this.val$map.get(Type.CAPE), Type.CAPE, this.this$1.val$skinAvailableCallback);
      }
   }
}
