package net.badlion.a;
import mc.*;


class QM implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   private final Qw aHM;
   QM(Qw var1) {
      this.aHM = var1;
   }

   public void d(Float var1) {
      double var2 = var1 / 100.0F;
      db.minecraft.getGameSettings().r(var2);
   }
}
