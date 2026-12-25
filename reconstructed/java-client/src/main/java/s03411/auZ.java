package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class auZ implements Comparator<auW> {
   public int compare(auW var1, auW var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((auW)var1, (auW)var2);
   }

   public int a(auW var1, auW var2) {
      return Long.compare(var2.getTimestamp(), var1.getTimestamp());
   }
}
