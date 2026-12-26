package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QV implements Ui<String> {





   private final Qw aHM;
   private final azX aHF;
   private final String aHN;
   QV(Qw var1, azX var2, String var3) {
      this.aHM = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aHF.k("ofSky", this.aHN.equals(var1));
   }
}
