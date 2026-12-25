package net.badlion.a;
import mc.*;


import com.google.common.base.Predicate;

class atb implements Predicate<Ve> {
   public boolean apply(Ve var1) {
      return this.g(var1);
   }
   public boolean apply(Object var1) {
      return this.g((Ve)var1);
   }

   private final asZ bYr;
   atb(asZ var1) {
      this.bYr = var1;
   }

   public boolean g(Ve var1) {
      return var1.aal();
   }
}
