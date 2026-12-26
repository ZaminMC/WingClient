package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QE implements Ui<String> {





   private final Qw aHM;
   private final String aHN;
   QE(Qw var1, String var2) {
      this.aHM = var1;
      this.aHN = var2;
   }

   public void onChange(@Nullable String var1) {
      boolean var2 = this.aHN.equals(var1);
      db.minecraft.getGameSettings().em(var2);
   }
}
