package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class wo implements Function<Xe, String> {
   public String apply(Xe var1) {
      return this.b(var1);
   }
   public String apply(Object var1) {
      return this.b((Xe)var1);
   }

   private final wf QT;
   wo(wf var1) {
      this.QT = var1;
   }

   public String b(Xe var1) {
      return var1.getDisplayName();
   }
}
