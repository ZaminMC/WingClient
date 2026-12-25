package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class afI implements Comparator<afK> {
   public int compare(afK var1, afK var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((afK)var1, (afK)var2);
   }

   public int a(afK var1, afK var2) {
      return var1.getName().compareTo(var2.getName());
   }
}
