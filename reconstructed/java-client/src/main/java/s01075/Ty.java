package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Ty implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Tr aKk;
   Ty(Tr var1) {
      this.aKk = var1;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.dI("http://optifine.net/shaderPacks");
   }
}
