package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class PS implements Um<Float> {
   public String format(Float var1) {
      return this.b(var1);
   }
   public String format(Object var1) {
      return this.b((Float)var1);
   }

   private final PP aGD;
   PS(PP var1) {
      this.aGD = var1;
   }

   public String b(@Nullable Float var1) {
      return var1 == null ? "" : var1.toString();
   }
}
