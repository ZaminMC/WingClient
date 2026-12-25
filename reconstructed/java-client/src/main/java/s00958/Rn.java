package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rn implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final QX aIh;
   private final String aHN;
   Rn(QX var1, String var2) {
      this.aIh = var1;
      this.aHN = var2;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.getGameSettings().setFullscreen(this.aHN.equals(var1));
   }
}
