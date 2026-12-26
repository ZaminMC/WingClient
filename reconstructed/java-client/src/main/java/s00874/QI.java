package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class QI implements Um<Float> {





   private final Qw aHM;
   private final String aHS;
   private final String aHT;
   QI(Qw var1, String var2, String var3) {
      this.aHM = var1;
      this.aHS = var2;
      this.aHT = var3;
   }

   public String format(@Nullable Float var1) {
      String var2 = "" + var1.intValue();
      if (var1 == 0.0F) {
         var2 = this.aHS;
      }

      return this.aHT + ": " + var2;
   }
}
