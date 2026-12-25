package net.badlion.a;
import mc.*;


class vU implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final vP QB;
   private final vP.a QC;
   vU(vP var1, vP.a var2) {
      this.QB = var1;
      this.QC = var2;
   }

   public Boolean oX() {
      return this.QC.equals(this.QB.QA);
   }
}
