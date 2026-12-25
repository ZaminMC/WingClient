package net.badlion.a;
import mc.*;


import com.google.common.base.Predicate;

class aBk implements Predicate<ye> {
   public boolean apply(ye var1) {
      return this.c(var1);
   }
   public boolean apply(Object var1) {
      return this.c((ye)var1);
   }

   private final aBj crt;
   aBk(aBj var1) {
      this.crt = var1;
   }

   public boolean c(ye var1) {
      return var1.yR();
   }
}
