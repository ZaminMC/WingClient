package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Qp implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final Qm aHE;
   private final azX aHF;
   private final Qm.a aHD;
   private final Uh aHG;
   Qp(Qm var1, azX var2, Qm.a var3, Uh var4) {
      this.aHE = var1;
      this.aHF = var2;
      this.aHD = var3;
      this.aHG = var4;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k(Qm.a.access$000(this.aHD), this.aHG.translate("options.on").equals(var1));
      if (this.aHD == Qm.a.ANIMATED_TEXTURES) {
         db.jS.bFA();
      }
   }
}
