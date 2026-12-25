package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class sP implements Function<Hp<?>, Boolean> {
   public Boolean apply(Hp var1) {
      return this.a(var1);
   }
   public Boolean apply(Object var1) {
      return this.a((Hp)var1);
   }

   private final sA NK;
   sP(sA var1) {
      this.NK = var1;
   }

   public Boolean a(Hp<?> var1) {
      return sA.a(this.NK) == var1;
   }
}
