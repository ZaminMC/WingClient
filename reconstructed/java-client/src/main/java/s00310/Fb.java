package net.badlion.a;
import mc.*;


import java.net.URISyntaxException;

class Fb implements At.a {
   private final Fa afw;
   Fb(Fa var1) {
      this.afw = var1;
   }

   @Override
   public void onClick() {
      try {
         db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "theme-manager"));
      } catch (URISyntaxException var2) {
         db.minecraft.dI("https://store.badlion.net/category/premium");
      }
   }
}
