package net.badlion.a;
import mc.*;


import java.util.Comparator;

class ahu implements Comparator<ahG> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((ahG)(var1), var2);
   }



   private final aht bfB;
   ahu(aht var1) {
      this.bfB = var1;
   }

   public int a(ahG var1, ahG var2) {
      return Long.compare(var1.aBb().getTime(), var2.aBb().getTime());
   }
}
