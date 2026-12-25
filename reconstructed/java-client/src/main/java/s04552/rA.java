package net.badlion.a;
import mc.*;


import java.util.Comparator;

class rA implements Comparator<YB> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((YB)(var1), var2);
   }



   private final ry Ms;
   rA(ry var1) {
      this.Ms = var1;
   }

   public int a(YB var1, YB var2) {
      return var1.getName().compareTo(var2.getName());
   }
}
