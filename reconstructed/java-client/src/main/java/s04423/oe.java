package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class oe implements Comparator<aoH> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((aoH)(var1), var2);
   }



   public int a(aoH var1, aoH var2) {
      return Double.compare(var2.c(nY.BAZAAR_SELL), var1.c(nY.BAZAAR_SELL));
   }
}
