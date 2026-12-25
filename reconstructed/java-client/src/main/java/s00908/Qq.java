package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Qq implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Qm aHE;
   Qq(Qm var1, String[] var2) {
      this.aHE = var1;
      this.aHH = var2;
   }

   public void dx(@Nullable String var1) {
      for (int var2 = 0; var2 < this.aHH.length; var2++) {
         if (this.aHH[var2].equals(var1)) {
            db.minecraft.getGameSettings().dx(var2);
            break;
         }
      }
   }
}
