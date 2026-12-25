package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class aKR implements Comparator<aKP> {
   public int compare(aKP var1, aKP var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aKP)var1, (aKP)var2);
   }

   public int a(aKP var1, aKP var2) {
      int var3 = var1.cLR.get();
      int var4 = var2.cLR.get();
      return var4 == var3 ? var1.bGr().getFileName().compareTo(var2.bGr().getFileName()) : var4 - var3;
   }
}
