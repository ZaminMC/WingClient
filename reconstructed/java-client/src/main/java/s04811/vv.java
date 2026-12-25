package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class vv implements Comparator<OJ> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((OJ)(var1), var2);
   }



   public int a(OJ var1, OJ var2) {
      return -var1.getFile().getName().compareToIgnoreCase(var2.getFile().getName());
   }
}
