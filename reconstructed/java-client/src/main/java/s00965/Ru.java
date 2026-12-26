package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Ru implements Ui<String> {





   private final Rq aIn;
   private final String aHN;
   private final azX aHF;
   Ru(Rq var1, String var2, azX var3) {
      this.aIn = var1;
      this.aHN = var2;
      this.aHF = var3;
   }

   public void onChange(@Nullable String var1) {
      boolean var2 = this.aHN.equals(var1);
      this.aHF.k(Rq.a.access$000((net.badlion.a.Rq.a)RqNames.SMART_ANIMATIONS), var2);
      aNx.update(var2);
      db.minecraft.Vg();
   }
}
