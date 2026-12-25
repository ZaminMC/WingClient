package net.badlion.a;
import mc.*;


class agl implements net.badlion.clientcommon.util.co<Yq> {
   public Yq get() {
      return this.aAb();
   }

   private final agf bdG;
   private final Yq Gk;
   agl(agf var1, Yq var2) {
      this.bdG = var1;
      this.Gk = var2;
   }

   public Yq aAb() {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      return var1 != null ? var1.getModFromName(this.Gk.getName()) : null;
   }
}
