package net.badlion.a;
import mc.*;


import java.util.Comparator;

final class CS implements Comparator<UD> {
   public int compare(UD var1, UD var2) {
      return this.a(var1, var2);
   }
   public int compare(Object var1, Object var2) {
      return this.a((UD)var1, (UD)var2);
   }

   public int a(UD var1, UD var2) {
      if (var1.Wp() == UD.a.DIRECTORY && var2.Wp() != UD.a.DIRECTORY) {
         return -1;
      } else {
         return var1.Wp() != UD.a.DIRECTORY && var2.Wp() == UD.a.DIRECTORY ? 1 : var1.getName().compareTo(var2.getName());
      }
   }
}
