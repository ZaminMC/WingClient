package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QQ implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   private final Qw aHM;
   private final azX aHF;
   QQ(Qw var1, azX var2) {
      this.aHM = var1;
      this.aHF = var2;
   }

   public void d(@Nullable Float var1) {
      this.aHF.k("ofCloudsHeight", var1 / 100.0F);
   }
}
