package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rn implements Ui<String> {





   private final QX aIh;
   private final String aHN;
   Rn(QX var1, String var2) {
      this.aIh = var1;
      this.aHN = var2;
   }

   public void onChange(@Nullable String var1) {
      db.minecraft.getGameSettings().setFullscreen(this.aHN.equals(var1));
   }
}
