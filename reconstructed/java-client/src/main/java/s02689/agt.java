package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agt implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final agf bdG;
   agt(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && !db.getInstance().fI().q(tN.class) && !db.getInstance().fI().p(hS.class)) {
         db.getInstance().fI().f(new tO());
      }

      return var1;
   }
}
