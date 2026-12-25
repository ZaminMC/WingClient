package net.badlion.a;
import mc.*;


class QC implements Um<Double> {
   public String format(Double var1) {
      return this.a(var1);
   }
   public String format(Object var1) {
      return this.a((Double)var1);
   }

   private final Qw aHM;
   private final Uh aHG;
   private final String aHR;
   QC(Qw var1, Uh var2, String var3) {
      this.aHM = var1;
      this.aHG = var2;
      this.aHR = var3;
   }

   public String a(Double var1) {
      return this.aHG.c(this.aHR, var1);
   }
}
