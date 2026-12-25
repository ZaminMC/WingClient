package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agi implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final agf bdG;
   agi(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1) {
         if (this.bdG.azn().running) {
            this.bdG.azn().stop();
         }

         aig var2 = db.getInstance().fC().ayt().ayV();
         if (var2 == aig.PLAY) {
            db.getInstance().fC().ayn();
         } else {
            db.getInstance().fC().ayo();
         }
      }

      return var1;
   }
}
