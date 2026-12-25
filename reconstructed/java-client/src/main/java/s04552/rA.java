package net.badlion.a;
import mc.*;


import java.util.Comparator;

class rA implements Comparator<YB> {
   public int compare(YB var1, YB var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((YB)var1, (YB)var2);
   }

   private final ry Ms;
   rA(ry var1) {
      this.Ms = var1;
   }

   public int a(YB var1, YB var2) {
      return var1.getName().compareTo(var2.getName());
   }
}
