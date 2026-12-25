package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class vv implements Comparator<OJ> {
   public int compare(OJ var1, OJ var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((OJ)var1, (OJ)var2);
   }

   public int a(OJ var1, OJ var2) {
      return -var1.getFile().getName().compareToIgnoreCase(var2.getFile().getName());
   }
}
