package net.badlion.a;
import mc.*;


class QJ implements Um<Integer> {
   public String format(Integer var1) {
      return this.i(var1);
   }
   public String format(Object var1) {
      return this.i((Integer)var1);
   }

   private final Qw aHM;
   private final Uh aHG;
   private final String aHU;
   QJ(Qw var1, Uh var2, String var3, String[] var4) {
      this.aHM = var1;
      this.aHG = var2;
      this.aHU = var3;
      this.aHV = var4;
   }

   public String i(Integer var1) {
      return this.aHG.c(this.aHU, this.aHV[var1]);
   }
}
