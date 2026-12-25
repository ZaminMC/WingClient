package mc;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import java.util.HashMap;
import net.badlion.a.aij;
import net.badlion.a.db;

class bnp$3 implements Runnable {
   private final bnp.a val$skinAvailableCallback;
   private final boolean val$forceUpdateIfEmpty;
   private final boolean val$requireSecure;
   private final GameProfile val$profile;
   private final bnp this$0;
   bnp$3(bnp var1, GameProfile var2, boolean var3, boolean var4, bnp.a var5) {
      this.this$0 = var1;
      this.val$profile = var2;
      this.val$requireSecure = var3;
      this.val$forceUpdateIfEmpty = var4;
      this.val$skinAvailableCallback = var5;
   }

   @Override
   public void run() {
      HashMap var1 = Maps.newHashMap();

      try {
         var1.putAll(bnp.a(this.this$0).getTextures(this.val$profile, this.val$requireSecure));
      } catch (InsecureTextureException var3) {
      }

      if (var1.isEmpty()
         && (db.getInstance().fC().ayu().equals(aij.PLAYBACK) || this.val$forceUpdateIfEmpty || this.val$profile.getId().equals(ave.A().L().e().getId()))) {
         var1.putAll(bnp.a(this.this$0).getTextures(bnp.a(this.this$0).fillProfileProperties(this.val$profile, false), false));
      }

      ave.A().a(new bnp$3$1(this, var1));
   }
}
