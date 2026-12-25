package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class vw implements Comparator<WK> {
   public int compare(WK var1, WK var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((WK)var1, (WK)var2);
   }

   public int a(WK var1, WK var2) {
      return -var1.aix().compareToIgnoreCase(var2.aix());
   }
}
