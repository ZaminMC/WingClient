package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class afI implements Comparator<afK> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((afK)(var1), var2);
   }



   public int a(afK var1, afK var2) {
      return var1.getName().compareTo(var2.getName());
   }
}
