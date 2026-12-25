package mc;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;

class bdc$1 implements bnp.a {
   private final bdc this$0;
   bdc$1(bdc var1) {
      this.this$0 = var1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(Type var1, jy var2, MinecraftProfileTexture var3) {
      switch (var1) {
         case SKIN:
            bdc.a(this.this$0, var2);
            bdc.a(this.this$0, var3.getMetadata("model"));
            if (bdc.a(this.this$0) == null) {
               bdc.a(this.this$0, "default");
            }
            break;
         case CAPE:
            bdc.b(this.this$0, var2);
      }
   }
}
