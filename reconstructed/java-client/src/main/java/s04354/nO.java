package net.badlion.a;
import mc.*;


import com.google.common.base.Predicate;

final class nO implements Predicate<aoH> {
   public boolean apply(aoH var1) {
      return this.a(var1);
   }
   public boolean apply(Object var1) {
      return this.a((aoH)var1);
   }

   public boolean a(aoH var1) {
      return var1.aSe().contains(nK.ACCESSORIES.getCategory());
   }
}
