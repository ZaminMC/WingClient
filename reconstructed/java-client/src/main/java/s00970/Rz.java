package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rz implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Rq aIn;
   private final azX aHF;
   private final String aHN;
   Rz(Rq var1, azX var2, String var3) {
      this.aIn = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k(Rq.a.access$000(Rq.a.DYNAMIC_UPDATES), this.aHN.equals(var1));
   }
}
