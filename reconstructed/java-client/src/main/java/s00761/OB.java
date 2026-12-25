package net.badlion.a;
import mc.*;


class OB implements At.a {
   private final OA aDy;
   private final aIc aDx;
   OB(OA var1, aIc var2) {
      this.aDy = var1;
      this.aDx = var2;
   }

   @Override
   public void onClick() {
      aHU var1 = OA.a(this.aDy).n(this.aDx.bzl());
      if (var1 != null) {
         OA.a(this.aDy).Rx().a(var1, false);
      }
   }
}
