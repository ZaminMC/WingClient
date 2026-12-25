package net.badlion.a;
import mc.*;


class Cp implements net.badlion.clientcommon.util.co<String> {
   private final Ck aax;
   private final int aay;
   Cp(Ck var1, int var2) {
      this.aax = var1;
      this.aay = var2;
   }

   public String get() {
      return Ck.b(this.aax).R(this.aay).getName();
   }
}
