package net.badlion.a;
import mc.*;


class Qo implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   private final Qm aHE;
   private final azX aHF;
   private final Qm.a aHD;
   Qo(Qm var1, azX var2, Qm.a var3) {
      this.aHE = var1;
      this.aHF = var2;
      this.aHD = var3;
   }

   public void j(Integer var1) {
      this.aHF.k(Qm.a.access$000(this.aHD), var1);
   }
}
