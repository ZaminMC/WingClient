package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class awM implements Comparator<awO> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((awO)(var1), var2);
   }



   public int a(awO var1, awO var2) {
      return var1.total - var2.total;
   }
}
