package net.badlion.a;
import mc.*;


import java.util.Comparator;

class rl implements Comparator<YB> {
   public int compare(YB var1, YB var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((YB)var1, (YB)var2);
   }

   private final ri Mc;
   rl(ri var1) {
      this.Mc = var1;
   }

   public int a(YB var1, YB var2) {
      return Integer.compare(var1.anU(), var2.anU());
   }
}
