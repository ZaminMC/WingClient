package net.badlion.a;
import mc.*;


import java.util.Comparator;

class jE implements Comparator<aCU> {
   public int compare(aCU var1, aCU var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aCU)var1, (aCU)var2);
   }

   private final jn BR;
   jE(jn var1) {
      this.BR = var1;
   }

   public int a(aCU var1, aCU var2) {
      return Boolean.compare(var2.isActive(), var1.isActive());
   }
}
