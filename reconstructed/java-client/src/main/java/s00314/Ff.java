package net.badlion.a;
import mc.*;


class Ff implements net.badlion.clientcommon.util.cu<String> {
   public float f(String var1) {
      return this.cc(var1);
   }
   public float f(Object var1) {
      return this.cc((String)var1);
   }

   private final Fe afJ;
   private final float afI;
   Ff(Fe var1, float var2) {
      this.afJ = var1;
      this.afI = var2;
   }

   public float cc(String var1) {
      return db.customFontManager.a(MT.OPEN_SANS_BOLD, this.afI, var1);
   }
}
