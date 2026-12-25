package net.badlion.a;
import mc.*;


class mY implements At.a {
   private final mW Gj;
   private final Yq Gk;
   mY(mW var1, Yq var2) {
      this.Gj = var1;
      this.Gk = var2;
   }

   @Override
   public void onClick() {
      db.minecraft.dI(this.Gk.getWikiUrl());
   }
}
