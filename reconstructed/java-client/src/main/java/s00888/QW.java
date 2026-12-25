package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QW implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Qw aHM;
   private final azX aHF;
   private final String aHN;
   QW(Qw var1, azX var2, String var3) {
      this.aHM = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k("ofStars", this.aHN.equals(var1));
   }
}
