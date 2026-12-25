package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class awN implements Comparator<awO> {
   public int compare(awO var1, awO var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((awO)var1, (awO)var2);
   }

   public int a(awO var1, awO var2) {
      return var2.total - var1.total;
   }
}
