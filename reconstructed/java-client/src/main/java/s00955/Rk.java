package net.badlion.a;
import mc.*;


class Rk implements Ui<Integer> {





   private final QX aIh;
   private final azX aHF;
   private final QX.a aIg;
   Rk(QX var1, azX var2, QX.a var3) {
      this.aIh = var1;
      this.aHF = var2;
      this.aIg = var3;
   }

   public void onChange(Integer var1) {
      int var2 = (var1 + 1) * 900;
      this.aHF.k(QX.a.access$000(this.aIg), var2);
   }
}
