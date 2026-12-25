package net.badlion.a;
import mc.*;


import java.util.Comparator;

public class PK implements Comparator<PJ> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((PJ)(var1), var2);
   }



   public int a(PJ var1, PJ var2) {
      int var3 = var2.userTalkPower - var1.userTalkPower;
      return var3 != 0 ? var3 : var1.name.compareToIgnoreCase(var2.name);
   }
}
