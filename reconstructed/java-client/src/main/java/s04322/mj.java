package net.badlion.a;
import mc.*;


import com.google.common.base.Predicate;
import java.util.Locale;

class mj implements Predicate<aeN> {
   public boolean apply(aeN var1) {
      return this.b(var1);
   }
   public boolean apply(Object var1) {
      return this.b((aeN)var1);
   }

   private final mh EW;
   private final String EX;
   mj(mh var1, String var2) {
      this.EW = var1;
      this.EX = var2;
   }

   public boolean b(aeN var1) {
      return var1.BB().getDisplayName().toLowerCase(Locale.ROOT).contains(this.EX);
   }
}
