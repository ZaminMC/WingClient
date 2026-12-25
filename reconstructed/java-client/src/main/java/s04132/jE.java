package net.badlion.a;
import mc.*;


import java.util.Comparator;

class jE implements Comparator<aCU> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((aCU)(var1), var2);
   }



   private final jn BR;
   jE(jn var1) {
      this.BR = var1;
   }

   public int a(aCU var1, aCU var2) {
      return Boolean.compare(var2.isActive(), var1.isActive());
   }
}
