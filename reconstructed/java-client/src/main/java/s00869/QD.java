package net.badlion.a;
import mc.*;


class QD implements Ui<Double> {





   private final Qw aHM;
   QD(Qw var1) {
      this.aHM = var1;
   }

   public void onChange(Double var1) {
      db.getInstance().fK().k("ofFogStart", var1);
   }
}
