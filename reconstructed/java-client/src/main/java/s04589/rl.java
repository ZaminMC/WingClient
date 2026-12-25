package net.badlion.a;
import mc.*;


import java.util.Comparator;

class rl implements Comparator<YB> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((YB)(var1), var2);
   }



   private final ri Mc;
   rl(ri var1) {
      this.Mc = var1;
   }

   public int a(YB var1, YB var2) {
      return Integer.compare(var1.anU(), var2.anU());
   }
}
