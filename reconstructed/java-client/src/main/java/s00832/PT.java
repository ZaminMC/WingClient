package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class PT implements Um<Float> {





   private final PP aGD;
   private final String aGE;
   PT(PP var1, String var2) {
      this.aGD = var1;
      this.aGE = var2;
   }

   public String format(@Nullable Float var1) {
      return var1 == null ? this.aGE : this.aGE + var1;
   }
}
