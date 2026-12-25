package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class vA implements Comparator<WK> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((WK)(var1), var2);
   }



   public int a(WK var1, WK var2) {
      long var3 = 0L;
      long var5 = 0L;
      if (var1.getResourcePackFile() != null) {
         var3 = var1.getResourcePackFile().lastModified();
      }

      if (var2.getResourcePackFile() != null) {
         var5 = var2.getResourcePackFile().lastModified();
      }

      return -Long.compare(var3, var5);
   }
}
