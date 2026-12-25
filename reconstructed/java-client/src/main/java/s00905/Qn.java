package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Qn implements Um<Integer> {
   public String format(Integer var1) {
      return this.i(var1);
   }
   public String format(Object var1) {
      return this.i((Integer)var1);
   }

   private final Qm aHE;
   private final Qm.a aHD;
   Qn(Qm var1, Qm.a var2) {
      this.aHE = var1;
      this.aHD = var2;
   }

   public String i(@Nullable Integer var1) {
      int var2 = var1 == null ? 0 : var1;
      return this.aHD + ": " + this.aHD.getSettings()[var2];
   }
}
