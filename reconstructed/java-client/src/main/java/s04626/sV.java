package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class sV implements Function<Hp<?>, Boolean> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.a((Hp<?>)(var1));
   }



   private final sA NK;
   sV(sA var1) {
      this.NK = var1;
   }

   public Boolean a(Hp<?> var1) {
      return sA.a(this.NK) == var1;
   }
}
