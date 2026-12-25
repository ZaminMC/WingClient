package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

class Rp implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final QX aIh;
   private final azX aHF;
   private final QX.a aIg;
   private final String aHN;
   Rp(QX var1, azX var2, QX.a var3, String var4) {
      this.aIh = var1;
      this.aHF = var2;
      this.aIg = var3;
      this.aHN = var4;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k(QX.a.access$000(this.aIg), this.aHN.equals(var1));
   }
}
