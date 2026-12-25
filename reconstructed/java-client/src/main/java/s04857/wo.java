package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class wo implements Function<Xe, String> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.b((Xe)(var1));
   }



   private final wf QT;
   wo(wf var1) {
      this.QT = var1;
   }

   public String b(Xe var1) {
      return var1.getDisplayName();
   }
}
