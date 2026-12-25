package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class od implements Comparator<aoH> {
   public int compare(aoH var1, aoH var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aoH)var1, (aoH)var2);
   }

   public int a(aoH var1, aoH var2) {
      return Double.compare(var2.c(nY.AVG_BIN), var1.c(nY.AVG_BIN));
   }
}
