package mc;
import com.google.common.cache.CacheLoader;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;

class bnp$1 extends CacheLoader<GameProfile, Map<Type, MinecraftProfileTexture>> {
   private final bnp this$0;
   bnp$1(bnp var1) {
      this.this$0 = var1;
   }

   public Map<Type, MinecraftProfileTexture> a(GameProfile var1) {
      return ave.A().aa().getTextures(var1, false);
   }
}
