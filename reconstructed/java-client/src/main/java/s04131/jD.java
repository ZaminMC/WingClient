package net.badlion.a;
import mc.*;


import java.util.Comparator;

class jD implements Comparator<aCU> {
   public int compare(aCU var1, aCU var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aCU)var1, (aCU)var2);
   }

   private final jn BR;
   jD(jn var1) {
      this.BR = var1;
   }

   public int a(aCU var1, aCU var2) {
      return Boolean.compare(jn.b(this.BR).contains(var2.brJ()), jn.b(this.BR).contains(var1.brJ()));
   }
}
