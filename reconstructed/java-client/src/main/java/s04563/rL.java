package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class rL implements Function<Boolean, Boolean> {





   private final rE Mv;
   private final dO Mx;
   rL(rE var1, dO var2) {
      this.Mv = var1;
      this.Mx = var2;
   }

   public Boolean apply(Boolean var1) {
      this.Mx.jj().setEnabled(var1);
      return var1;
   }
}
