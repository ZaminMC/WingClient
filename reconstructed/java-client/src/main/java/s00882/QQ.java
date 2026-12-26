package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QQ implements Ui<Float> {





   private final Qw aHM;
   private final azX aHF;
   QQ(Qw var1, azX var2) {
      this.aHM = var1;
      this.aHF = var2;
   }

   public void onChange(@Nullable Float var1) {
      this.aHF.k("ofCloudsHeight", var1 / 100.0F);
   }
}
