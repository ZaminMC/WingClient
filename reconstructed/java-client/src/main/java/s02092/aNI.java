package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class aNI implements Comparator<aNH> {
   public int compare(aNH var1, aNH var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((aNH)var1, (aNH)var2);
   }

   public int a(aNH var1, aNH var2) {
      return Integer.compare(var2.name().length(), var1.name().length());
   }
}
