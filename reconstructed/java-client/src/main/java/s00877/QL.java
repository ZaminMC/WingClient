package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QL implements Um<Float> {
   public java.lang.String format(java.lang.Object var1) {
      return this.b((Float)(var1));
   }



   private final Qw aHM;
   private final String aHW;
   QL(Qw var1, String var2) {
      this.aHM = var1;
      this.aHW = var2;
   }

   public String b(@Nullable Float var1) {
      return this.aHW + ": " + var1.intValue() + "%";
   }
}
