package net.badlion.a;
import mc.*;


import java.util.Comparator;

class um implements Comparator<ahD> {
   public int compare(ahD var1, ahD var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((ahD)var1, (ahD)var2);
   }

   private final ul OY;
   um(ul var1) {
      this.OY = var1;
   }

   public int a(ahD var1, ahD var2) {
      return Long.compare(var1.getTime(), var2.getTime());
   }
}
