package net.badlion.a;
import mc.*;


class lp implements At.a {
   private final lm DD;
   private final kW DC;
   private final UE DE;
   lp(lm var1, kW var2, UE var3) {
      this.DD = var1;
      this.DC = var2;
      this.DE = var3;
   }

   @Override
   public void onClick() {
      this.DC.a(this.DE);
      this.DD.close();
   }
}
