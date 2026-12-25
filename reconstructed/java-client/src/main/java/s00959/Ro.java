package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Ro implements Ui<String> {
   public void onChange(java.lang.Object var1) {
      this.dx((String)(var1));
   }



   private final QX aIh;
   private final String aIm;
   Ro(QX var1, String var2) {
      this.aIh = var1;
      this.aIm = var2;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.getGameSettings().eq(this.aIm.equals(var1));
   }
}
