package net.badlion.a;
import mc.*;


class jV implements At.a {
   private final jS Ce;
   private final aNG BU;
   jV(jS var1, aNG var2) {
      this.Ce = var1;
      this.BU = var2;
   }

   @Override
   public void onClick() {
      if (this.Ce.BL != this.BU) {
         this.Ce.BL = this.BU;
         this.Ce.pS();
         this.Ce.pY();
         this.Ce.pZ();
      }
   }
}
