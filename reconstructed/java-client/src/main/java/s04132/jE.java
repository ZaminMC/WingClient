package net.badlion.a;
import mc.*;


import java.util.Comparator;

class jE implements Comparator<aCU> {





   private final jn BR;
   jE(jn var1) {
      this.BR = var1;
   }

   public int compare(aCU var1, aCU var2) {
      return Boolean.compare(var2.isActive(), var1.isActive());
   }
}
