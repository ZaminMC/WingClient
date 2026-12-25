package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Ri implements Ui<String> {
   public void onChange(java.lang.Object var1) {
      this.dx((String)(var1));
   }



   private final QX aIh;
   private final String aHN;
   Ri(QX var1, String var2) {
      this.aIh = var1;
      this.aHN = var2;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.getGameSettings().ee(this.aHN.equals(var1));
   }
}
