package net.badlion.a;
import mc.*;


class QB implements Ui<Integer> {
   public void onChange(Integer var1) {
      this.j(var1);
   }
   public void onChange(Object var1) {
      this.j((Integer)var1);
   }

   private final Qw aHM;
   private final String aHQ;
   private final azX aHF;
   QB(Qw var1, String var2, String[] var3, azX var4) {
      this.aHM = var1;
      this.aHQ = var2;
      this.aHP = var3;
      this.aHF = var4;
   }

   public void j(Integer var1) {
      boolean var2 = this.aHQ.equals(this.aHP[var1]);
      this.aHF.k("ofFogType", var2 ? 2 : 3);
      db.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().setValue(!var2);
   }
}
