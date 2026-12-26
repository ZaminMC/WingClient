package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rz implements Ui<String> {





   private final Rq aIn;
   private final azX aHF;
   private final String aHN;
   Rz(Rq var1, azX var2, String var3) {
      this.aIn = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void onChange(@Nullable String var1) {
      this.aHF.k(Rq.a.access$000((net.badlion.a.Rq.a)RqNames.DYNAMIC_UPDATES), this.aHN.equals(var1));
   }
}
