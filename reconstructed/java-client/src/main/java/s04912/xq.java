package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class xq implements Comparator<aAn> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((aAn)(var1), var2);
   }



   public int a(aAn var1, aAn var2) {
      return -var1.getName().compareToIgnoreCase(var2.getName());
   }
}
