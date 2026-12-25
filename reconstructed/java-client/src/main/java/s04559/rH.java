package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class rH implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final rE Mv;
   private final eh Mw;
   rH(rE var1, eh var2) {
      this.Mv = var1;
      this.Mw = var2;
   }

   public Boolean d(Boolean var1) {
      this.Mw.jj().setEnabled(var1);
      return var1;
   }
}
