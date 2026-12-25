package net.badlion.a;
import mc.*;


class vF implements At.a {
   private final vC Qt;
   vF(vC var1) {
      this.Qt = var1;
   }

   @Override
   public void onClick() {
      awE.ckU = !awE.ckU;
      vC.j(this.Qt).setLabel(awE.ckU ? LC.b("Hide Selection") : LC.b("Show Selection"));
   }
}
