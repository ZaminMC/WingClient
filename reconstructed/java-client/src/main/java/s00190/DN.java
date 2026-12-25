package net.badlion.a;
import mc.*;


class DN implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final DM ada;
   private final hX acZ;
   private final YB Md;
   DN(DM var1, hX var2, YB var3) {
      this.ada = var1;
      this.acZ = var2;
      this.Md = var3;
   }

   public Boolean oX() {
      return this.acZ.pm() == this.Md;
   }
}
