package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QI implements Um<Float> {
   public String format(Float var1) {
      return this.b(var1);
   }
   public String format(Object var1) {
      return this.b((Float)var1);
   }

   private final Qw aHM;
   private final String aHS;
   private final String aHT;
   QI(Qw var1, String var2, String var3) {
      this.aHM = var1;
      this.aHS = var2;
      this.aHT = var3;
   }

   public String b(@Nullable Float var1) {
      String var2 = "" + var1.intValue();
      if (var1 == 0.0F) {
         var2 = this.aHS;
      }

      return this.aHT + ": " + var2;
   }
}
