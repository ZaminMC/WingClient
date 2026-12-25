package net.badlion.a;
import mc.*;


import java.util.Comparator;

class YF implements Comparator<YB> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((YB)(var1), var2);
   }



   private final YE aRQ;
   YF(YE var1) {
      this.aRQ = var1;
   }

   public int a(YB var1, YB var2) {
      if (var1.getName().equals("Vanilla")) {
         return -1;
      } else {
         return var2.getName().equals("Vanilla") ? 1 : var1.getName().compareTo(var2.getName());
      }
   }
}
