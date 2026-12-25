package mc;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.awt.image.BufferedImage;

class bnp$2 implements bfm {
   private final MinecraftProfileTexture val$profileTexture;
   private final jy val$resourcelocation;
   private final Type val$localvar_loadSkin_1;
   private final bnp.a val$skinAvailableCallback;
   private final bfm val$iimagebuffer;
   private final bnp this$0;
   bnp$2(bnp var1, bfm var2, bnp.a var3, Type var4, jy var5, MinecraftProfileTexture var6) {
      this.this$0 = var1;
      this.val$iimagebuffer = var2;
      this.val$skinAvailableCallback = var3;
      this.val$localvar_loadSkin_1 = var4;
      this.val$resourcelocation = var5;
      this.val$profileTexture = var6;
   }

   public BufferedImage a(BufferedImage var1) {
      if (this.val$iimagebuffer != null) {
         var1 = this.val$iimagebuffer.a(var1);
      }

      return var1;
   }

   public void a() {
      if (this.val$iimagebuffer != null) {
         this.val$iimagebuffer.a();
      }

      if (this.val$skinAvailableCallback != null) {
         this.val$skinAvailableCallback.a(this.val$localvar_loadSkin_1, this.val$resourcelocation, this.val$profileTexture);
      }
   }
}
