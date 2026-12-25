package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class xq implements Comparator<aAn> {
   public int compare(aAn var1, aAn var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aAn)var1, (aAn)var2);
   }

   public int a(aAn var1, aAn var2) {
      return -var1.getName().compareToIgnoreCase(var2.getName());
   }
}
