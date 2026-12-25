package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class agg implements Function<Boolean, Boolean> {
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
   public Boolean apply(Object var1) {
      return this.d((Boolean)var1);
   }

   private final agf bdG;
   agg(agf var1) {
      this.bdG = var1;
   }

   public Boolean d(Boolean var1) {
      afR var2 = db.getInstance().fC();
      if (var1 && this.bdG.isEnabled() && !var2.ayv() && db.minecraft.kA() != null) {
         if (var2.isRecording()) {
            var2.stopRecording();
         } else {
            var2.startRecording();
         }

         return true;
      } else {
         return false;
      }
   }
}
