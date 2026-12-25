package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class abl implements Function<Boolean, Boolean> {
   public java.lang.Object apply(java.lang.Object var1) {
      return this.d((Boolean)(var1));
   }



   private final abk aUH;
   abl(abk var1) {
      this.aUH = var1;
   }

   public Boolean d(Boolean var1) {
      if (!this.aUH.isEnabled()) {
         return false;
      } else if (var1 && db.minecraft.US() == null) {
         if (!db.getInstance().fI().p(nB.class)) {
            abk.a(this.aUH);
         } else {
            db.getInstance().fI().o(nB.class);
         }

         return true;
      } else {
         return false;
      }
   }
}
