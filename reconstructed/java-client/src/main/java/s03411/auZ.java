package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class auZ implements Comparator<auW> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((auW)(var1), var2);
   }



   public int a(auW var1, auW var2) {
      return Long.compare(var2.getTimestamp(), var1.getTimestamp());
   }
}
