package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class ea implements Function<Boolean, Boolean> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.d((Boolean)(var1));
   }



   private final dX oH;
   ea(dX var1) {
      this.oH = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && db.minecraft.US() == null && !db.getInstance().fC().ayv()) {
         db.getInstance().fI().h(vC.class);
         return true;
      } else {
         return false;
      }
   }
}
