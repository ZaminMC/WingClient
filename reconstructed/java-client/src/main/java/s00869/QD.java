package net.badlion.a;
import mc.*;


class QD implements Ui<Double> {
   public void onChange(Double var1) {
      this.b(var1);
   }
   public void onChange(Object var1) {
      this.b((Double)var1);
   }

   private final Qw aHM;
   QD(Qw var1) {
      this.aHM = var1;
   }

   public void b(Double var1) {
      db.getInstance().fK().k("ofFogStart", var1);
   }
}
