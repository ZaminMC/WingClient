package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class nZ implements Comparator<aoH> {
   public int compare(aoH var1, aoH var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aoH)var1, (aoH)var2);
   }

   public int a(aoH var1, aoH var2) {
      return var1.aSf().compareTo(var2.aSf());
   }
}
