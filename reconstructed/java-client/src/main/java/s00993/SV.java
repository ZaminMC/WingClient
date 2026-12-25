package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class SV implements Um<Float> {
   public String format(Float var1) {
      return this.b(var1);
   }
   public String format(Object var1) {
      return this.b((Float)var1);
   }

   private final ST aJC;
   private final Um aJD;
   private final String aJE;
   SV(ST var1, Um var2, String var3) {
      this.aJC = var1;
      this.aJD = var2;
      this.aJE = var3;
   }

   public String b(@Nullable Float var1) {
      return this.aJD != null ? this.aJD.format(var1) : this.aJE.toString() + ": " + var1;
   }
}
