package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class vw implements Comparator<WK> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((WK)(var1), var2);
   }



   public int a(WK var1, WK var2) {
      return -var1.aix().compareToIgnoreCase(var2.aix());
   }
}
