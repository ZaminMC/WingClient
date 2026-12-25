package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class sw implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final sv Nw;
   sw(sv var1) {
      this.Nw = var1;
   }

   public Boolean d(Boolean var1) {
      sv.a(this.Nw).cu(var1);
      return var1;
   }
}
